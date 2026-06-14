package ltc.movementservice.controller;

import jakarta.validation.Valid;
import ltc.movementservice.dto.MovementRequest;
import ltc.movementservice.entity.Movement;
import ltc.movementservice.service.MovementService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public class MovementController {
    private final MovementService movementService;
    public MovementController(MovementService movementService) {
        this.movementService = movementService;
    }
    @PostMapping
    public Movement create(@Valid @RequestBody MovementRequest request) {
        return movementService.create(request);
    }
    @GetMapping
    public List<Movement> getAll() {
        return movementService.getAll();
    }
    @GetMapping("/product/{productId}")
    public List<Movement> getByProductId(@PathVariable Long productId) {
        return movementService.getByProductId(productId);
    }
}
