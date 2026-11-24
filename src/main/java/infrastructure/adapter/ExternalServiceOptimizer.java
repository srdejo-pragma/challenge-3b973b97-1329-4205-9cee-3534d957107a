// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapter;

import domain.model.IAComponent;
import domain.port.ExternalServiceClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ExternalServiceOptimizer {

    private static final Logger logger = LoggerFactory.getLogger(ExternalServiceOptimizer.class);
    private final ExternalServiceClient externalServiceClient;
    private final List<String> optimizationLog;

    public ExternalServiceOptimizer(ExternalServiceClient externalServiceClient) {
        this.externalServiceClient = externalServiceClient;
        this.optimizationLog = new ArrayList<>();
    }

    public void optimizeExternalServices() {
      throw new UnsupportedOperationException("TODO(reto): optimizeExternalServices");
    }

    public List<String> documentExternalChanges() {
      throw new UnsupportedOperationException("TODO(reto): documentExternalChanges");
    }

    private boolean shouldOptimize(IAComponent.ServiceInteraction interaction) {
      throw new UnsupportedOperationException("TODO(reto): shouldOptimize");
    }

    private void logOptimization(String componentName, String serviceName) {
      throw new UnsupportedOperationException("TODO(reto): logOptimization");
    }
}