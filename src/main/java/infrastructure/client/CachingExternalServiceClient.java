package infrastructure.client;

import domain.model.IAComponent.ServiceInteraction;
import domain.port.ExternalServiceClient;
import infrastructure.cache.TtlCache;
import io.micrometer.core.instrument.FunctionCounter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.util.List;

/**
 * Decorador del cliente HTTP: cachea las lecturas al servicio externo (interacciones y uso de recursos)
 * y elimina llamadas repetidas. La escritura (optimize) nunca se cachea e invalida las interacciones.
 */
@Primary
@Component
public class CachingExternalServiceClient implements ExternalServiceClient {

    private final ExternalServiceClient delegate;
    private final TtlCache<String, List<ServiceInteraction>> interactionsCache;
    private final TtlCache<String, Double> usageCache;

    @Autowired
    public CachingExternalServiceClient(HttpExternalServiceClient delegate,
                                        MeterRegistry registry,
                                        @Value("${app.cache.interactions-ttl-seconds:300}") long interactionsTtlSeconds,
                                        @Value("${app.cache.usage-ttl-seconds:30}") long usageTtlSeconds,
                                        @Value("${app.cache.max-entries:500}") int maxEntries) {
        this(delegate,
                new TtlCache<>(interactionsTtlSeconds * 1000, maxEntries, Clock.systemUTC()),
                new TtlCache<>(usageTtlSeconds * 1000, maxEntries, Clock.systemUTC()));
        register(registry, "interactions", interactionsCache);
        register(registry, "usage", usageCache);
    }

    CachingExternalServiceClient(ExternalServiceClient delegate,
                                 TtlCache<String, List<ServiceInteraction>> interactionsCache,
                                 TtlCache<String, Double> usageCache) {
        this.delegate = delegate;
        this.interactionsCache = interactionsCache;
        this.usageCache = usageCache;
    }

    @Override
    public List<ServiceInteraction> fetchServiceInteractions(String componentName) {
        return interactionsCache.get(componentName, () -> List.copyOf(delegate.fetchServiceInteractions(componentName)));
    }

    @Override
    public void optimizeServiceInteraction(String componentId, String serviceName) {
        delegate.optimizeServiceInteraction(componentId, serviceName);
        interactionsCache.clear();
    }

    @Override
    public double measureResourceUsage(String resourceId) {
        return usageCache.get(resourceId, () -> delegate.measureResourceUsage(resourceId));
    }

    private static void register(MeterRegistry registry, String name, TtlCache<?, ?> cache) {
        FunctionCounter.builder("external.cache.hits", cache, TtlCache::hits).tag("cache", name).register(registry);
        FunctionCounter.builder("external.cache.misses", cache, TtlCache::misses).tag("cache", name).register(registry);
    }
}
