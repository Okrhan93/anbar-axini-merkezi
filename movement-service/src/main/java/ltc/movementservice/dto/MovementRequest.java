package ltc.movementservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import ltc.movementservice.entity.MovementType;

public class MovementRequest {
    @NotNull
    private Long productId;
    @NotNull
    private MovementType type;
    @NotNull
    @Min(1)
    private Integer quantity;
    private String note;
    public MovementRequest() {
    }
    public Long getProductId() {
        return productId;
    }
    public MovementType getType() {
        return type;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public String getNote() {
        return note;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    public void setType(MovementType type) {
        this.type = type;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    public void setNote(String note) {
        this.note = note;
    }
}
