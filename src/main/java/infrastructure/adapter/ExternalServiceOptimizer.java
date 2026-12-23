// Optimizacion de servicios externos: filtra por umbrales, prioriza por impacto, procesa por lotes
// en paralelo (hilos virtuales), reintenta con backoff y aisla los fallos de cada llamada.
package infrastructure.adapter;

import domain.model.IAComponent;
import domain.port.ExternalServiceClient;
import domain.port.IAComponentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class ExternalServiceOptimizer {

    private static final Logger logger = LoggerFactory.getLogger(ExternalServiceOptimizer.class);

    private final ExternalServiceClient externalServiceClient;
    private final IAComponentRepository repository;
    private final double thresholdLatencyMs;
    private final int thresholdFrequencyPerHour;
    private final int batchSize;
    private final int retryAttempts;
    private final long backoffMs;
    private final List<String> optimizationLog;
    private final Set<String> alreadyOptimized = ConcurrentHashMap.newKeySet();

    public ExternalServiceOptimizer(ExternalServiceClient externalServiceClient) {
        this(externalServiceClient, null, 100, 50, 10, 3, 0);
    }

    @Autowired
    public ExternalServiceOptimizer(ExternalServiceClient externalServiceClient,
                                    IAComponentRepository repository,
                                    @Value("${app.optimization.threshold-latency-ms:100}") double thresholdLatencyMs,
                                    @Value("${app.optimization.threshold-frequency-per-hour:50}") int thresholdFrequencyPerHour,
                                    @Value("${app.optimization.batch-size:10}") int batchSize,
                                    @Value("${app.external-services.retry-attempts:3}") int retryAttempts,
                                    @Value("${app.optimization.retry-backoff-ms:200}") long backoffMs) {
        this.externalServiceClient = externalServiceClient;
        this.repository = repository;
        this.thresholdLatencyMs = thresholdLatencyMs;
        this.thresholdFrequencyPerHour = thresholdFrequencyPerHour;
        this.batchSize = Math.max(1, batchSize);
        this.retryAttempts = Math.max(1, retryAttempts);
        this.backoffMs = Math.max(0, backoffMs);
        this.optimizationLog = Collections.synchronizedList(new ArrayList<>());
    }

    public record OptimizationSummary(int candidates, int optimized, int failed, int skipped) {
    }

    /** Optimiza todos los componentes del repositorio. Sin repositorio configurado no hace nada. */
    public void optimizeExternalServices() {
        if (repository == null) {
            logger.warn("Sin repositorio de componentes: no hay nada que optimizar");
            return;
        }
        optimizeExternalServices(repository.findAll());
    }

    public OptimizationSummary optimizeExternalServices(List<IAComponent> components) {
        if (components == null || components.isEmpty()) {
            return new OptimizationSummary(0, 0, 0, 0);
        }
        List<Task> tasks = new ArrayList<>();
        int skipped = 0;
        for (IAComponent component : components) {
            if (component == null || component.id() == null || component.serviceInteractions() == null) {
                continue;
            }
            for (IAComponent.ServiceInteraction interaction : component.serviceInteractions()) {
                if (!shouldOptimize(interaction)) {
                    skipped++;
                } else if (alreadyOptimized.contains(key(component.name(), interaction.serviceName()))) {
                    skipped++;
                } else {
                    tasks.add(new Task(component, interaction));
                }
            }
        }
        // Mayor impacto primero: latencia * frecuencia.
        tasks.sort(Comparator.comparingDouble(Task::impact).reversed());

        AtomicInteger optimized = new AtomicInteger();
        AtomicInteger failed = new AtomicInteger();
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int from = 0; from < tasks.size(); from += batchSize) {
                List<Task> batch = tasks.subList(from, Math.min(from + batchSize, tasks.size()));
                List<Future<?>> running = new ArrayList<>();
                for (Task task : batch) {
                    running.add(executor.submit(() -> {
                        if (callWithRetry(task)) {
                            optimized.incrementAndGet();
                        } else {
                            failed.incrementAndGet();
                        }
                    }));
                }
                for (Future<?> future : running) {
                    awaitQuietly(future);
                }
            }
        }
        return new OptimizationSummary(tasks.size(), optimized.get(), failed.get(), skipped);
    }

    public List<String> documentExternalChanges() {
        synchronized (optimizationLog) {
            return List.copyOf(optimizationLog);
        }
    }

    private boolean shouldOptimize(IAComponent.ServiceInteraction interaction) {
        if (interaction == null || interaction.serviceName() == null) {
            return false;
        }
        return interaction.averageLatencyMs() > thresholdLatencyMs
                || interaction.frequencyPerHour() >= thresholdFrequencyPerHour;
    }

    private void logOptimization(String componentName, String serviceName) {
        String entry = Instant.now() + " optimized component=" + componentName + " service=" + serviceName;
        optimizationLog.add(entry);
        logger.info(entry);
    }

    private boolean callWithRetry(Task task) {
        String componentName = task.component().name();
        String serviceName = task.interaction().serviceName();
        for (int attempt = 1; attempt <= retryAttempts; attempt++) {
            try {
                externalServiceClient.optimizeServiceInteraction(task.component().id().toString(), serviceName);
                alreadyOptimized.add(key(componentName, serviceName));
                logOptimization(componentName, serviceName);
                return true;
            } catch (RuntimeException ex) {
                logger.warn("Intento {}/{} fallido para {}/{}: {}", attempt, retryAttempts, componentName, serviceName, ex.getMessage());
                if (attempt < retryAttempts && !pause(backoffMs * attempt)) {
                    return false;
                }
            }
        }
        logger.error("Se agotaron los reintentos para {}/{}", componentName, serviceName);
        return false;
    }

    private boolean pause(long millis) {
        if (millis <= 0) {
            return true;
        }
        try {
            Thread.sleep(millis);
            return true;
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    private void awaitQuietly(Future<?> future) {
        try {
            future.get();
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        } catch (Exception ex) {
            logger.error("Fallo inesperado en una tarea de optimizacion", ex);
        }
    }

    private static String key(String componentName, String serviceName) {
        return componentName + "/" + serviceName;
    }

    private record Task(IAComponent component, IAComponent.ServiceInteraction interaction) {
        double impact() {
            return interaction.averageLatencyMs() * interaction.frequencyPerHour();
        }
    }
}
