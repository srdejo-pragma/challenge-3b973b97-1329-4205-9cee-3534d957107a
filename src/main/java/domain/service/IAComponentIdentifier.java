package domain.service;

import domain.model.IAComponent;
import domain.port.IAComponentRepository;
import domain.port.ExternalServiceClient;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

public class IAComponentIdentifier {
    private final IAComponentRepository repository;
    private final ExternalServiceClient externalServiceClient;

    public IAComponentIdentifier(IAComponentRepository repository,
                               ExternalServiceClient externalServiceClient) {
        this.repository = repository;
        this.externalServiceClient = externalServiceClient;
    }

    public IAComponent identifyComponent(UUID componentId) {
        IAComponent component = repository.findById(componentId)
                .orElseThrow(() -> new IllegalArgumentException("Component not found"));

        return enrichComponent(component);
    }

    public IAComponent identifyComponent(IAComponent component) {
        return enrichComponent(component);
    }

    private IAComponent enrichComponent(IAComponent component) {
        List<IAComponent.ServiceInteraction> interactions =
                externalServiceClient.fetchServiceInteractions(component.name());

        List<IAComponent.Resource> updatedResources = component.resources().stream()
                .map(resource -> {
                    double currentUsage = externalServiceClient.measureResourceUsage(resource.resourceId());
                    return new IAComponent.Resource(
                            resource.resourceId(),
                            resource.type(),
                            resource.allocatedAmount(),
                            currentUsage,
                            resource.unit()
                    );
                })
                .collect(Collectors.toList());

        return new IAComponent(
                component.id(),
                component.name(),
                component.description(),
                updatedResources,
                interactions,
                component.optimizationStatus()
        );
    }

    public List<IAComponent> identifyAllComponents() {
        return repository.findAll().stream()
                .map(this::identifyComponent)
                .collect(Collectors.toList());
    }

    public List<IAComponent> identifyComponentsByOptimizationStatus(IAComponent.OptimizationStatus status) {
        return repository.findByOptimizationStatus(status).stream()
                .map(this::identifyComponent)
                .collect(Collectors.toList());
    }
}