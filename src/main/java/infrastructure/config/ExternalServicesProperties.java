package infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.external-services")
public record ExternalServicesProperties(
        String baseUrl,
        int connectionTimeoutMs,
        int readTimeoutMs) {
}
