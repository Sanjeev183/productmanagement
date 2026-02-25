package com.example.productmanagement.service.impl;

import com.example.productmanagement.dto.ProductRequestDTO;
import com.example.productmanagement.dto.ProductResponseDTO;
import com.example.productmanagement.entity.Product;
import com.example.productmanagement.exception.ErrorMessages;
import com.example.productmanagement.exception.ProductNotFoundException;
import com.example.productmanagement.mapper.ProductMapper;
import com.example.productmanagement.repository.ProductRepository;
import com.example.productmanagement.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    // Constructor Injection
    public ProductServiceImpl(ProductRepository productRepository,
                              ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    // ================= CREATE =================
    @Override
    public ProductResponseDTO createProduct(@Valid ProductRequestDTO dto) {
        Product product = productMapper.toEntity(dto);
        Product saved = productRepository.save(product);
        return productMapper.toResponseDto(saved);
    }

    // ================= READ ALL =================
    @Override
    public List<ProductResponseDTO> getAllProducts() {
        List<ProductResponseDTO> list = productRepository.findAll()
                .stream()
                .map(productMapper::toResponseDto)
                .collect(Collectors.toList());

        Collections.reverse(list);
        return list;
    }

    // ================= READ BY ID =================
    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                ErrorMessages.PRODUCT_NOT_FOUND + id
                        )
                );

        return productMapper.toResponseDTO(product);
    }


    // ================= UPDATE =================
    @Override
    public ProductResponseDTO updateProduct(Long id, @Valid ProductRequestDTO dto) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with id: " + id));

        productMapper.updateEntityFromDto(dto, existingProduct);
        Product updatedProduct = productRepository.save(existingProduct);

        return productMapper.toResponseDto(updatedProduct);
    }

    // ================= DELETE =================
    @Override
    public boolean deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException("Product not found with id: " + id));

        productRepository.delete(product);
        return true;
    }

    // ================= MAX PRICE =================
    @Override
    public ProductResponseDTO getMaxPriceProduct() {
        Product product = productRepository.findAll(Sort.by("price").descending())
                .stream()
                .findFirst()
                .orElseThrow(() ->
                        new ProductNotFoundException("No products found"));

        return productMapper.toResponseDto(product);
    }

    // ================= MIN PRICE =================
    @Override
    public ProductResponseDTO getMinPriceProduct() {
        Product product = productRepository.findAll(Sort.by("price").ascending())
                .stream()
                .findFirst()
                .orElseThrow(() ->
                        new ProductNotFoundException("No products found"));

        return productMapper.toResponseDto(product);
    }

    // ================= SEARCH =================
    @Override
    public List<ProductResponseDTO> searchByName(String name) {
        List<ProductResponseDTO> list = productRepository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(productMapper::toResponseDto)
                .collect(Collectors.toList());

        if (list.isEmpty()) {
            throw new ProductNotFoundException("No products found with name: " + name);
        }

        Collections.reverse(list);
        return list;
    }

    // ================= SORT =================
    @Override
    public List<ProductResponseDTO> sortProducts(String field, String dir) {
        Sort sort = dir.equalsIgnoreCase("desc")
                ? Sort.by(field).descending()
                : Sort.by(field).ascending();

        List<ProductResponseDTO> list = productRepository.findAll(sort)
                .stream()
                .map(productMapper::toResponseDto)
                .collect(Collectors.toList());

        if (list.isEmpty()) {
            throw new ProductNotFoundException("No products found");
        }

        Collections.reverse(list);
        return list;
    }

    // ================= PAGINATION =================
    @Override
    public Page<ProductResponseDTO> getProducts(int page, int size,
                                                String sortBy, String dir) {

        Sort sort = dir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<ProductResponseDTO> result = productRepository
                .findAll(pageable)
                .map(productMapper::toResponseDto);

        if (result.isEmpty()) {
            throw new ProductNotFoundException("No products found");
        }

        return result;
    }
}
