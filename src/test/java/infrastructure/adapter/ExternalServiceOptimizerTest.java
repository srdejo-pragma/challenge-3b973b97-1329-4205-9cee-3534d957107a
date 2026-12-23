package infrastructure.adapter;

import domain.model.IAComponent;
import domain.model.IAComponent.ServiceInteraction;
import domain.model.IAComponent.ServiceInteraction.InteractionType;
import domain.port.ExternalServiceClient;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

class ExternalServiceOptimizerTest {

    private final ExternalServiceClient client = mock(ExternalServiceClient.class);
    private final ExternalServiceOptimizer optimizer = new ExternalServiceOptimizer(client);

    private IAComponent component(ServiceInteraction... interactions) {
        return new IAComponent(UUID.randomUUID(), "comp", "d", List.of(), List.of(interactions),
                IAComponent.OptimizationStatus.NOT_OPTIMIZED);
    }

    private ServiceInteraction interaction(String name, int freq, double latency) {
        return new ServiceInteraction(name, "e", InteractionType.API_CALL, freq, latency);
    }

    @Test
    void optimizesOnlyInteractionsAboveThresholds() {
        IAComponent c = component(interaction("slow", 1, 500), interaction("busy", 900, 5), interaction("idle", 1, 5));
        var summary = optimizer.optimizeExternalServices(List.of(c));
        assertEquals(2, summary.optimized());
        assertEquals(1, summary.skipped());
        verify(client, never()).optimizeServiceInteraction(anyString(), org.mockito.ArgumentMatchers.eq("idle"));
        assertEquals(2, optimizer.documentExternalChanges().size());
    }

    @Test
    void retriesAndIsolatesFailures() {
        IAComponent c = component(interaction("bad", 100, 500), interaction("good", 100, 500));
        doThrow(new RuntimeException("503")).when(client).optimizeServiceInteraction(anyString(), org.mockito.ArgumentMatchers.eq("bad"));
        var summary = optimizer.optimizeExternalServices(List.of(c));
        assertEquals(1, summary.optimized());
        assertEquals(1, summary.failed());
        verify(client, times(3)).optimizeServiceInteraction(anyString(), org.mockito.ArgumentMatchers.eq("bad"));
    }

    @Test
    void doesNotRepeatAlreadyOptimizedAndHandlesNulls() {
        IAComponent c = component(interaction("slow", 100, 500));
        optimizer.optimizeExternalServices(List.of(c));
        optimizer.optimizeExternalServices(List.of(c));
        verify(client, times(1)).optimizeServiceInteraction(anyString(), org.mockito.ArgumentMatchers.eq("slow"));
        assertEquals(0, optimizer.optimizeExternalServices(null).candidates());
    }
}
