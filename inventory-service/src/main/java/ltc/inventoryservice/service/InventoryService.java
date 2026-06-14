package ltc.inventoryservice.service;

import ltc.inventoryservice.dto.InventoryRequest;
import ltc.inventoryservice.dto.StockUpdateRequest;
import ltc.inventoryservice.entity.Inventory;
import ltc.inventoryservice.exception.DuplicateResourceException;
import ltc.inventoryservice.exception.InvalidStockOperationException;
import ltc.inventoryservice.exception.ResourceNotFoundException;
import ltc.inventoryservice.repository.InventoryRepository;
import ltc.inventoryservice.websocket.StockNotification;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {
    private final InventoryRepository inventoryRepository;
    private final MovementClientService movementClientService;
    private final SimpMessagingTemplate messagingTemplate;
    public InventoryService(InventoryRepository inventoryRepository,
                            MovementClientService movementClientService,
                            SimpMessagingTemplate messagingTemplate) {
        this.inventoryRepository = inventoryRepository;
        this.movementClientService = movementClientService;
        this.messagingTemplate = messagingTemplate;
    }
    public Inventory createInventory(InventoryRequest request) {
        if (inventoryRepository.existsByProductId(request.getProductId())) {
            throw new DuplicateResourceException("Bu məhsul üçün inventory artıq mövcuddur.");
        }
        Inventory inventory = new Inventory();
        inventory.setProductId(request.getProductId());
        inventory.setQuantity(request.getQuantity());
        inventory.setMinThreshold(request.getMinThreshold());
        Inventory savedInventory = inventoryRepository.save(inventory);
        sendNotification("Yeni inventory yaradıldı", savedInventory.getProductId(), savedInventory.getQuantity());
        return savedInventory;
    }
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }
    public Inventory getInventoryByProductId(Long productId) {
        return inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory tapılmadı."));
    }
    public Inventory addStock(StockUpdateRequest request) {
        Inventory inventory = getInventoryByProductId(request.getProductId());
        inventory.setQuantity(inventory.getQuantity() + request.getQuantity());
        Inventory updated = inventoryRepository.save(inventory);
        movementClientService.recordMovement(request.getProductId(), "IN", request.getQuantity(), "Stock added");
        sendNotification("Stok əlavə edildi", updated.getProductId(), updated.getQuantity());
        return updated;
    }
    public Inventory removeStock(StockUpdateRequest request) {
        Inventory inventory = getInventoryByProductId(request.getProductId());
        if (inventory.getQuantity() < request.getQuantity()) {
            throw new InvalidStockOperationException("Stok kifayət deyil.");
        }
        inventory.setQuantity(inventory.getQuantity() - request.getQuantity());
        Inventory updated = inventoryRepository.save(inventory);
        movementClientService.recordMovement(request.getProductId(), "OUT", request.getQuantity(), "Stock removed");
        if (updated.getQuantity() <= updated.getMinThreshold()) {
            sendNotification("Kritik stok həddi: məhsul minimum səviyyəyə düşdü", updated.getProductId(), updated.getQuantity());
        } else {
            sendNotification("Stok azaldıldı", updated.getProductId(), updated.getQuantity());
        }
        return updated;
    }
    public List<Inventory> getLowStockItems() {
        return inventoryRepository.findAll()
                .stream()
                .filter(item -> item.getQuantity() <= item.getMinThreshold())
                .toList();
    }
    private void sendNotification(String message, Long productId, Integer quantity) {
        StockNotification notification = new StockNotification(message, productId, quantity);
        messagingTemplate.convertAndSend("/topic/stock", notification);
    }
}
