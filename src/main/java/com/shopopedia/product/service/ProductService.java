package com.shopopedia.product.service;

import com.shopopedia.product.dto.CreateProductRequest;
import com.shopopedia.product.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(CreateProductRequest request);

    ProductResponse getProductById(Long id);

    List<ProductResponse> getProducts(String category, String keyword);
}