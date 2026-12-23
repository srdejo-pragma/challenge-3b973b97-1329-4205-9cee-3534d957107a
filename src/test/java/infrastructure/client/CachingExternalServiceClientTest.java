package infrastructure.client;

import domain.model.IAComponent.ServiceInteraction;
import domain.port.ExternalServiceClient;
import infrastructure.cache.TtlCache;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class CachingExternalServiceClientTest {

    private final ExternalServiceClient delegate = mock(ExternalServiceClient.class);
    private final CachingExternalServiceClient client = new CachingExternalServiceClient(delegate,
            new TtlCache<>(60_000, 10, Clock.systemUTC()), new TtlCache<>(60_000, 10, Clock.systemUTC()));

    @Test
    void repeatedReadsHitTheExternalServiceOnce() {
        when(delegate.measureResourceUsage("r1")).thenReturn(5.0);
        client.measureResourceUsage("r1");
        client.measureResourceUsage("r1");
        verify(delegate, times(1)).measureResourceUsage("r1");
    }

    @Test
    void optimizeInvalidatesInteractions() {
        when(delegate.fetchServiceInteractions("c")).thenReturn(List.of(
                new ServiceInteraction("s", "e", ServiceInteraction.InteractionType.API_CALL, 1, 1)));
        client.fetchServiceInteractions("c");
        client.optimizeServiceInteraction("id", "s");
        client.fetchServiceInteractions("c");
        verify(delegate, times(2)).fetchServiceInteractions("c");
    }
}
