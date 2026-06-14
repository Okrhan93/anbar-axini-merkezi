package ltc.movementservice.entity;



import jakarta.persistence.*;
import org.hibernate.annotations.Audited;

import java.time.LocalDateTime;


@Entity
@Audited.Table(name = "movements")


public class Movement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long productId;
    @Enumerated(EnumType.STRING)
    private MovementType type;
    private Integer quantity;
    private String note;
    private LocalDateTime createdAt;
    public Movement() {
    }
    public Movement(Long id, Long productId, MovementType type, Integer quantity, String note, LocalDateTime createdAt) {
        this.id = id;
        this.productId = productId;
        this.type = type;
        this.quantity = quantity;
        this.note = note;
        this.createdAt = createdAt;
    }
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
    public Long getId() {
        return id;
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
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setId(Long id) {
        this.id = id;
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
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
