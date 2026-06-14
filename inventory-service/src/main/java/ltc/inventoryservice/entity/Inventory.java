package ltc.inventoryservice.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Audited;

import java.time.LocalDateTime;

@Entity
@Audited.Table(name = "inventory")
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long productId;
    private Integer quantity;
    private Integer minThreshold;
    private LocalDateTime lastUpdated;
    @PrePersist
    @PreUpdate
    public void updateTimestamp() {
        this.lastUpdated = LocalDateTime.now();
    }
    public Inventory() {
    }
    public Inventory(Long id, Long productId, Integer quantity, Integer minThreshold, LocalDateTime lastUpdated) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.minThreshold = minThreshold;
        this.lastUpdated = lastUpdated;
    }
    public Long getId() {
        return id;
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
    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }
    public void setId(Long id) {
        this.id = id;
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
    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
}
