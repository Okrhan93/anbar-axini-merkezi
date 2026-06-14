package ltc.inventoryservice.graphql;

import ltc.inventoryservice.dto.InventoryRequest;
import ltc.inventoryservice.dto.StockUpdateRequest;
import ltc.inventoryservice.entity.Inventory;
import ltc.inventoryservice.service.InventoryService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class InventoryGraphQLController {
    private final InventoryService inventoryService;
    public InventoryGraphQLController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }
    @QueryMapping
    public List<Inventory> getAllInventory() {
        return inventoryService.getAllInventory();
    }
    @QueryMapping
    public Inventory getInventoryByProductId(@Argument Long productId) {
        return inventoryService.getInventoryByProductId(productId);
    }
    @QueryMapping
    public List<Inventory> getLowStockItems() {
        return inventoryService.getLowStockItems();
    }
    @MutationMapping
    public Inventory createInventory(@Argument Long productId,
                                     @Argument Integer quantity,
                                     @Argument Integer minThreshold) {
        InventoryRequest request = new InventoryRequest();
        request.setProductId(productId);
        request.setQuantity(quantity);
        request.setMinThreshold(minThreshold);
        return inventoryService.createInventory(request);
    }
    @MutationMapping
    public Inventory addStock(@Argument Long productId, @Argument Integer quantity) {
        StockUpdateRequest request = new StockUpdateRequest();
        request.setProductId(productId);
        request.setQuantity(quantity);
        return inventoryService.addStock(request);
    }
    @MutationMapping
    public Inventory removeStock(@Argument Long productId, @Argument Integer quantity) {
        StockUpdateRequest request = new StockUpdateRequest();
        request.setProductId(productId);
        request.setQuantity(quantity);
        return inventoryService.removeStock(request);
    }
}
