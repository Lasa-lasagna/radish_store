package com.radish.radish_store.service.mapper;

import com.radish.radish_store.controller.dto.ProductItemDTO;
import com.radish.radish_store.repository.entity.ProductEntity;

public class ProductMapper {
    public static ProductEntity fromDtoToEntity(
            ProductItemDTO itemDto,
            ProductEntity entity
    ) {
        entity.setName(itemDto.name());
        entity.setDescription(itemDto.description());
        entity.setPrice(itemDto.price());
        entity.setStock(itemDto.stock());

        //brand dubts
        entity.setBrandId(itemDto.brand());
        return entity;
    }

    public static ProductItemDTO fromEntityToDto(
            ProductEntity entity
    ) {
        return new ProductItemDTO(
                entity.getId(),
                entity.getName(),
                entity.getDescription(),
                entity.getPrice(),
                entity.getStock(),
                //brand dubts
                entity.getBrandId());
    }

    public static ProductItemDTO voidDto(){
        return new ProductItemDTO(
                null,
                null,
                null,
                null,
                null,
                null);
    }
}
