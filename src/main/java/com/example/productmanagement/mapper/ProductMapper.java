package com.example.productmanagement.mapper;

import com.example.productmanagement.dto.ProductRequestDTO;
import com.example.productmanagement.dto.ProductResponseDTO;
import com.example.productmanagement.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    // RequestDTO → Entity
    Product toEntity(ProductRequestDTO dto);

    // Entity → ResponseDTO
    ProductResponseDTO toResponseDto(Product product);

    // Update existing entity (VERY IMPORTANT)
    void updateEntityFromDto(ProductRequestDTO dto,
                             @MappingTarget Product product);

    ProductResponseDTO toResponseDTO(Product product);
}

