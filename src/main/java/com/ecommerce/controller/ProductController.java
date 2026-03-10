package com.ecommerce.controller;

import com.ecommerce.dto.ProductRequestDTO;
import com.ecommerce.dto.ProductResponseDTO;
import com.ecommerce.service.ProductService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // PUBLIC APIs
    @GetMapping
    public List<ProductResponseDTO> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductResponseDTO getProduct(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @GetMapping("/category/{name}")
    public List<ProductResponseDTO> getByCategory(@PathVariable String name) {
        return productService.getProductsByCategory(name);
    }

    //http://localhost:8080/products/search?keyword=smartphone
    @GetMapping("/search")
    public List<ProductResponseDTO> search(@RequestParam String keyword) {
        return productService.searchProducts(keyword);
    }

    // ADMIN APIs
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/admin")
    public ProductResponseDTO create(@RequestBody ProductRequestDTO dto) {
        return productService.createProduct(dto);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/admin/{id}")
    public ProductResponseDTO update(@PathVariable Long id,
                                     @RequestBody ProductRequestDTO dto) {
        return productService.updateProduct(id, dto);
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DeleteMapping("/admin/{id}")
    public void delete(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
