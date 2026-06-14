package ltc.productservice.controller;

import jakarta.validation.Valid;
import ltc.productservice.dto.ProductRequest;
import ltc.productservice.entity.Product;
import ltc.productservice.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public Product create(@Valid @RequestBody ProductRequest request) {
        return productService.createProduct(request);
    }
    @GetMapping
    public List<Product> getAll() {
        return productService.getAllProducts();
    }
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return productService.getProductById(id);
    }
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @Valid @RequestBody ProductRequest request) {
        return productService.updateProduct(id, request);
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Məhsul silindi.";
    }
}
