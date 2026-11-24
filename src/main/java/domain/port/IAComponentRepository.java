package domain.port;

import domain.model.IAComponent;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IAComponentRepository {
    IAComponent save(IAComponent component);
    Optional<IAComponent> findById(UUID id);
    List<IAComponent> findAll();
    void deleteById(UUID id);
    List<IAComponent> findByOptimizationStatus(IAComponent.OptimizationStatus status);
}