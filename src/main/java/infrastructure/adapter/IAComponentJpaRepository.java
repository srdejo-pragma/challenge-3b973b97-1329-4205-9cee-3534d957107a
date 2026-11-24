package infrastructure.adapter;

import domain.model.IAComponent;
import domain.port.IAComponentRepository;
import jakarta.persistence.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public interface IAComponentJpaRepository extends JpaRepository<IAComponentJpaRepository.IAComponentEntity, UUID> {

    List<IAComponentEntity> findByOptimizationStatusEntity(IAComponent.OptimizationStatus status);

    @Entity
    @Table(name = "ia_components")
    class IAComponentEntity {
        @Id
        private UUID id;
        private String name;
        private String description;

        @ElementCollection
        @CollectionTable(name = "component_resources", joinColumns = @JoinColumn(name = "component_id"))
        private List<ResourceEntity> resources;

        @ElementCollection
        @CollectionTable(name = "service_interactions", joinColumns = @JoinColumn(name = "component_id"))
        private List<ServiceInteractionEntity> serviceInteractions;

        @Enumerated(EnumType.STRING)
        private IAComponent.OptimizationStatus optimizationStatus;

        public IAComponent toDomain() {
            List<IAComponent.Resource> domainResources = resources.stream()
                    .map(ResourceEntity::toDomain)
                    .collect(Collectors.toList());

            List<IAComponent.ServiceInteraction> domainInteractions = serviceInteractions.stream()
                    .map(ServiceInteractionEntity::toDomain)
                    .collect(Collectors.toList());

            return new IAComponent(
                    id,
                    name,
                    description,
                    domainResources,
                    domainInteractions,
                    optimizationStatus
            );
        }

        public static IAComponentEntity fromDomain(IAComponent component) {
            IAComponentEntity entity = new IAComponentEntity();
            entity.id = component.id();
            entity.name = component.name();
            entity.description = component.description();

            entity.resources = component.resources().stream()
                    .map(ResourceEntity::fromDomain)
                    .collect(Collectors.toList());

            entity.serviceInteractions = component.serviceInteractions().stream()
                    .map(ServiceInteractionEntity::fromDomain)
                    .collect(Collectors.toList());

            entity.optimizationStatus = component.optimizationStatus();
            return entity;
        }

        @Embeddable
        static class ResourceEntity {
            private String resourceId;
            private String type;
            private double allocatedAmount;
            private double usedAmount;
            private String unit;

            public IAComponent.Resource toDomain() {
                return new IAComponent.Resource(
                        resourceId,
                        type,
                        allocatedAmount,
                        usedAmount,
                        unit
                );
            }

            public static ResourceEntity fromDomain(IAComponent.Resource resource) {
                ResourceEntity entity = new ResourceEntity();
                entity.resourceId = resource.resourceId();
                entity.type = resource.type();
                entity.allocatedAmount = resource.allocatedAmount();
                entity.usedAmount = resource.usedAmount();
                entity.unit = resource.unit();
                return entity;
            }
        }

        @Embeddable
        static class ServiceInteractionEntity {
            private String serviceName;
            private String endpoint;

            @Enumerated(EnumType.STRING)
            private IAComponent.ServiceInteraction.InteractionType type;

            private int frequencyPerHour;
            private double averageLatencyMs;

            public IAComponent.ServiceInteraction toDomain() {
                return new IAComponent.ServiceInteraction(
                        serviceName,
                        endpoint,
                        type,
                        frequencyPerHour,
                        averageLatencyMs
                );
            }

            public static ServiceInteractionEntity fromDomain(IAComponent.ServiceInteraction interaction) {
                ServiceInteractionEntity entity = new ServiceInteractionEntity();
                entity.serviceName = interaction.serviceName();
                entity.endpoint = interaction.endpoint();
                entity.type = interaction.type();
                entity.frequencyPerHour = interaction.frequencyPerHour();
                entity.averageLatencyMs = interaction.averageLatencyMs();
                return entity;
            }
        }
    }
}