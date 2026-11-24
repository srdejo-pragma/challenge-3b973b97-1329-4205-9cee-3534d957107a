package domain.port;

import domain.model.IAComponent.ServiceInteraction;
import java.util.List;

public interface ExternalServiceClient {
    List<ServiceInteraction> fetchServiceInteractions(String componentName);
    void optimizeServiceInteraction(String componentId, String serviceName);
    double measureResourceUsage(String resourceId);
}