package infrastructure.config;

import domain.port.ExternalServiceClient;
import domain.port.IAComponentRepository;
import domain.service.IAComponentIdentifier;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration
@EnableJpaRepositories(basePackages = "infrastructure.adapter")
@EntityScan(basePackages = "infrastructure.adapter")
@EnableConfigurationProperties(ExternalServicesProperties.class)
public class BeanConfiguration {

    @Bean
    public IAComponentIdentifier iaComponentIdentifier(IAComponentRepository repository,
                                                       ExternalServiceClient externalServiceClient) {
        return new IAComponentIdentifier(repository, externalServiceClient);
    }

    @Bean
    public RestClient externalServicesRestClient(ExternalServicesProperties properties) {
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(Duration.ofMillis(properties.connectionTimeoutMs()));
        requestFactory.setReadTimeout(Duration.ofMillis(properties.readTimeoutMs()));
        return RestClient.builder()
                .baseUrl(properties.baseUrl())
                .requestFactory(requestFactory)
                .build();
    }
}
