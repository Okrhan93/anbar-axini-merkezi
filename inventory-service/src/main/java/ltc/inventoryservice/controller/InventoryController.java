package ltc.inventoryservice.controller;

import jakarta.validation.Valid;
import ltc.inventoryservice.dto.InventoryRequest;
import ltc.inventoryservice.dto.StockUpdateRequest;
import ltc.inventoryservice.entity.Inventory;
import ltc.inventoryservice.service.InventoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    private final InventoryService inventoryService;
    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }
    @PostMapping
    public Inventory create(@Valid @RequestBody InventoryRequest request) {
        return inventoryService.createInventory(request);
    }
    @GetMapping
    public List<Inventory> getAll() {
        return inventoryService.getAllInventory();
    }
    @GetMapping("/{productId}")
    public Inventory getByProductId(@PathVariable Long productId) {
        return inventoryService.getInventoryByProductId(productId);
    }
    @PostMapping("/add")
    public Inventory addStock(@Valid @RequestBody StockUpdateRequest request) {
        return inventoryService.addStock(request);
    }
    @PostMapping("/remove")
    public Inventory removeStock(@Valid @RequestBody StockUpdateRequest request) {
        return inventoryService.removeStock(request);
    }
    @GetMapping("/low-stock")
    public List<Inventory> getLowStock() {
        return inventoryService.getLowStockItems();
    }
}
