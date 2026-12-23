package infrastructure.client;

import domain.model.IAComponent.ServiceInteraction;
import domain.port.ExternalServiceClient;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.List;

@Component
public class HttpExternalServiceClient implements ExternalServiceClient {

    private final RestClient restClient;

    public HttpExternalServiceClient(RestClient externalServicesRestClient) {
        this.restClient = externalServicesRestClient;
    }

    @Override
    public List<ServiceInteraction> fetchServiceInteractions(String componentName) {
        ServiceInteraction[] interactions = restClient.get()
                .uri("/components/{name}/interactions", componentName)
                .retrieve()
                .body(ServiceInteraction[].class);
        return interactions == null ? List.of() : Arrays.asList(interactions);
    }

    @Override
    public void optimizeServiceInteraction(String componentId, String serviceName) {
        restClient.post()
                .uri("/components/{id}/services/{service}/optimize", componentId, serviceName)
                .retrieve()
                .toBodilessEntity();
    }

    @Override
    public double measureResourceUsage(String resourceId) {
        Double usage = restClient.get()
                .uri("/resources/{id}/usage", resourceId)
                .retrieve()
                .body(Double.class);
        if (usage == null) {
            throw new IllegalStateException("External service returned no usage for resource " + resourceId);
        }
        return usage;
    }
}
