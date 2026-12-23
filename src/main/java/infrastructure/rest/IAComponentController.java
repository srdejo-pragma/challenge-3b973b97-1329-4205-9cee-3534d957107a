package infrastructure.rest;

import application.usecase.IAComponentUseCase;
import domain.model.IAComponent;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/components")
public class IAComponentController {

    private final IAComponentUseCase useCase;

    public IAComponentController(IAComponentUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public IAComponent register(@RequestBody IAComponent component) {
        return useCase.register(component);
    }

    @GetMapping
    public List<IAComponent> listAll() {
        return useCase.listAll();
    }

    @GetMapping("/{id}/identification")
    public IAComponent identify(@PathVariable UUID id) {
        return useCase.identify(id);
    }

    @GetMapping("/identification")
    public List<IAComponent> identifyByStatus(@RequestParam IAComponent.OptimizationStatus status) {
        return useCase.identifyByStatus(status);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable UUID id) {
        useCase.remove(id);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", ex.getMessage()));
    }
}
