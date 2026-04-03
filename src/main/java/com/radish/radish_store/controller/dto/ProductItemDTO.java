package com.radish.radish_store.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record ProductItemDTO(
        Long id ,

        @NotBlank
        String name,

        @NotBlank
        String description,

        @NotNull
        @Positive
        BigDecimal price,

        @NotNull
        @PositiveOrZero(message = "Stock cannot be negative please")
        Integer stock,

        @NotNull
        @Positive
        Long brand
        //Boolean active,
        //OffsetDateTime creationDate,
        //OffsetDateTime updateDate,
){
}

