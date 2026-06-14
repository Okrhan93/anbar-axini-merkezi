package ltc.productservice.dto;

import jakarta.validation.constraints.NotBlank;

public class ProductRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String sku;
    @NotBlank
    private String category;
    private String description;
    public ProductRequest() {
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
