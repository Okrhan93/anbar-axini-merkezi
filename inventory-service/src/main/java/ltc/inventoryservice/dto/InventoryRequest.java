package ltc.inventoryservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class InventoryRequest {
    @NotNull
    private Long productId;
    @NotNull
    @Min(0)
    private Integer quantity;
    @NotNull
    @Min(0)
    private Integer minThreshold;
    public InventoryRequest() {
    }
    public Long getProductId() {
        return productId;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public Integer getMinThreshold() {
        return minThreshold;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    public void setMinThreshold(Integer minThreshold) {
        this.minThreshold = minThreshold;
    }
}
