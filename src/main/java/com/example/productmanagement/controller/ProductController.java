package com.example.productmanagement.controller;

import com.example.productmanagement.dto.ProductRequestDTO;
import com.example.productmanagement.dto.ProductResponseDTO;
import com.example.productmanagement.exception.ProductNotFoundException;
import com.example.productmanagement.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(
            @Valid @RequestBody ProductRequestDTO dto) {

        ProductResponseDTO response = productService.createProduct(dto);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // READ BY ID
//    @GetMapping("/{id}")
//    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id) {
//        ProductResponseDTO product = productService.getProductById(id);
//        if (product == null) {
//            throw new ProductNotFoundException(id.toString());
//        }
//        return ResponseEntity.ok(product);
//    }
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }


    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestDTO dto) {

        ProductResponseDTO updated = productService.updateProduct(id, dto);
        if (updated == null) {
            throw new ProductNotFoundException(id.toString());
        }
        return ResponseEntity.ok(updated);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        boolean deleted = productService.deleteProduct(id); // return true if deleted
        if (!deleted) {
            throw new ProductNotFoundException(id.toString());
        }
        return ResponseEntity.noContent().build();
    }

    // MAX PRICE
    @GetMapping("/max")
    public ResponseEntity<ProductResponseDTO> getMaxPriceProduct() {
        ProductResponseDTO product = productService.getMaxPriceProduct();
        if (product == null) throw new ProductNotFoundException("No products found");
        return ResponseEntity.ok(product);
    }

    // MIN PRICE
    @GetMapping("/min")
    public ResponseEntity<ProductResponseDTO> getMinPriceProduct() {
        ProductResponseDTO product = productService.getMinPriceProduct();
        if (product == null) throw new ProductNotFoundException("No products found");
        return ResponseEntity.ok(product);
    }

    // SEARCH
    @GetMapping("/search")
    public ResponseEntity<List<ProductResponseDTO>> searchProducts(
            @RequestParam String name) {

        List<ProductResponseDTO> products = productService.searchByName(name);
        if (products.isEmpty()) throw new ProductNotFoundException("No products found for: " + name);
        return ResponseEntity.ok(products);
    }

    // SORT
    @GetMapping("/sort")
    public ResponseEntity<List<ProductResponseDTO>> sortProducts(
            @RequestParam String field,
            @RequestParam(defaultValue = "asc") String dir) {

        List<ProductResponseDTO> products = productService.sortProducts(field, dir);
        if (products.isEmpty()) throw new ProductNotFoundException("No products found");
        return ResponseEntity.ok(products);
    }

    // PAGINATION
    @GetMapping("/page")
    public ResponseEntity<Page<ProductResponseDTO>> getPaginatedProducts(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String dir) {

        Page<ProductResponseDTO> productsPage = productService.getProducts(page, size, sortBy, dir);
        if (productsPage.isEmpty()) throw new ProductNotFoundException("No products found");
        return ResponseEntity.ok(productsPage);
    }
}
