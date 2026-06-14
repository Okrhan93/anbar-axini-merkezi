package ltc.productservice.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "products", uniqueConstraints = {
        @UniqueConstraint(columnNames = "sku")
})
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String name;
    @NotBlank
    private String sku;
    @NotBlank
    private String category;
    private String description;
    public Product() {
    }
    public Product(Long id, String name, String sku, String category, String description) {
        this.id = id;
        this.name = name;
        this.sku = sku;
        this.category = category;
        this.description = description;
    }
    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getSku() {
        return sku;
    }
    public String getCategory() {
        return category;
    }
    public String getDescription() {
        return description;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setSku(String sku) {
        this.sku = sku;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setDescription(String description) {
        this.description = description;
    }

}
