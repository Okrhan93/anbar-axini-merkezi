package ltc.movementservice.service;

import ltc.movementservice.dto.MovementRequest;
import ltc.movementservice.entity.Movement;
import ltc.movementservice.repository.MovementRepository;

import java.util.List;

public class MovementService {
    private final MovementRepository movementRepository;
    public MovementService(MovementRepository movementRepository) {
        this.movementRepository = movementRepository;
    }
    public Movement create(MovementRequest request) {
        Movement movement = new Movement();
        movement.setProductId(request.getProductId());
        movement.setType(request.getType());
        movement.setQuantity(request.getQuantity());
        movement.setNote(request.getNote());
        return movementRepository.save(movement);
    }
    public List<Movement> getAll() {
        return movementRepository.findAll();
    }
    public List<Movement> getByProductId(Long productId) {
        return movementRepository.findByProductId(productId);
    }
}
