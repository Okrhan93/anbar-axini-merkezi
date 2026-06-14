package ltc.inventoryservice.websocket;

public class StockNotification {
    private String message;
    private Long productId;
    private Integer quantity;
    public StockNotification() {
    }
    public StockNotification(String message, Long productId, Integer quantity) {
        this.message = message;
        this.productId = productId;
        this.quantity = quantity;
    }
    public String getMessage() {
        return message;
    }
    public Long getProductId() {
        return productId;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
