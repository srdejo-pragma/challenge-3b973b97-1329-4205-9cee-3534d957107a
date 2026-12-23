package application.usecase;

import domain.model.IAComponent;
import domain.port.IAComponentRepository;
import domain.service.IAComponentIdentifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class IAComponentUseCase {

    private final IAComponentRepository repository;
    private final IAComponentIdentifier identifier;

    public IAComponentUseCase(IAComponentRepository repository, IAComponentIdentifier identifier) {
        this.repository = repository;
        this.identifier = identifier;
    }

    public IAComponent register(IAComponent component) {
        IAComponent toSave = new IAComponent(
                component.id() == null ? UUID.randomUUID() : component.id(),
                component.name(),
                component.description(),
                component.resources() == null ? List.of() : component.resources(),
                component.serviceInteractions() == null ? List.of() : component.serviceInteractions(),
                component.optimizationStatus() == null
                        ? IAComponent.OptimizationStatus.NOT_OPTIMIZED
                        : component.optimizationStatus());
        return repository.save(toSave);
    }

    public List<IAComponent> listAll() {
        return repository.findAll();
    }

    public IAComponent identify(UUID id) {
        return identifier.identifyComponent(id);
    }

    public List<IAComponent> identifyByStatus(IAComponent.OptimizationStatus status) {
        return identifier.identifyComponentsByOptimizationStatus(status);
    }

    public void remove(UUID id) {
        repository.deleteById(id);
    }
}
