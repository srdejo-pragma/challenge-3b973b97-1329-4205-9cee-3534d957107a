package domain.model;

import java.util.List;
import java.util.UUID;

public record IAComponent(
        UUID id,
        String name,
        String description,
        List<Resource> resources,
        List<ServiceInteraction> serviceInteractions,
        OptimizationStatus optimizationStatus) {

    public enum OptimizationStatus {
        NOT_OPTIMIZED,
        PARTIALLY_OPTIMIZED,
        FULLY_OPTIMIZED
    }

    public record Resource(
            String resourceId,
            String type,
            double allocatedAmount,
            double usedAmount,
            String unit) {
    }

    public record ServiceInteraction(
            String serviceName,
            String endpoint,
            InteractionType type,
            int frequencyPerHour,
            double averageLatencyMs) {

        public enum InteractionType {
            API_CALL,
            MESSAGE_QUEUE,
            DATABASE_QUERY,
            FILE_IO
        }
    }
}