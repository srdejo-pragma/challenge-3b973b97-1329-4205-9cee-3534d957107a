package infrastructure.rest;

import infrastructure.adapter.ExternalServiceOptimizer;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/optimization")
public class OptimizationController {

    private final ExternalServiceOptimizer optimizer;

    public OptimizationController(ExternalServiceOptimizer optimizer) {
        this.optimizer = optimizer;
    }

    @PostMapping("/run")
    public void run() {
        optimizer.optimizeExternalServices();
    }

    @GetMapping("/log")
    public List<String> log() {
        return optimizer.documentExternalChanges();
    }
}
