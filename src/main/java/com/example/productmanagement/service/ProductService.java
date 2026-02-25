package com.example.productmanagement.service;

import com.example.productmanagement.dto.ProductRequestDTO;
import com.example.productmanagement.dto.ProductResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    // CREATE
    ProductResponseDTO createProduct(ProductRequestDTO product);

    // READ ALL
    List<ProductResponseDTO> getAllProducts();

    // READ BY ID
    ProductResponseDTO getProductById(Long id);

    // UPDATE
    ProductResponseDTO updateProduct(Long id, ProductRequestDTO product);

    // DELETE
    boolean deleteProduct(Long id);

    // MAX PRICE
    ProductResponseDTO getMaxPriceProduct();

    // MIN PRICE
    ProductResponseDTO getMinPriceProduct();

    // SORT
    List<ProductResponseDTO> sortProducts(String field, String dir);

    // PAGINATION
    Page<ProductResponseDTO> getProducts(int page, int size, String sortBy, String dir);

    // SEARCH
    List<ProductResponseDTO> searchByName(String name);
}
