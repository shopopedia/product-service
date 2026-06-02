package com.shopopedia.product.dto;

public record ProductResponse(
        Long id,
        String name,
        String description,
        Double price,
        String category,
        Integer stock
) {
}