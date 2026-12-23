package infrastructure.adapter;

import domain.model.IAComponent;
import domain.port.IAComponentRepository;
import infrastructure.adapter.IAComponentJpaRepository.IAComponentEntity;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class IAComponentPersistenceAdapter implements IAComponentRepository {

    private final IAComponentJpaRepository jpaRepository;

    public IAComponentPersistenceAdapter(IAComponentJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    @Transactional
    public IAComponent save(IAComponent component) {
        return jpaRepository.save(IAComponentEntity.fromDomain(component)).toDomain();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IAComponent> findById(UUID id) {
        return jpaRepository.findById(id).map(IAComponentEntity::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IAComponent> findAll() {
        return jpaRepository.findAll().stream()
                .map(IAComponentEntity::toDomain)
                .toList();
    }

    @Override
    @Transactional
    public void deleteById(UUID id) {
        jpaRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<IAComponent> findByOptimizationStatus(IAComponent.OptimizationStatus status) {
        return jpaRepository.findByOptimizationStatus(status).stream()
                .map(IAComponentEntity::toDomain)
                .toList();
    }
}
