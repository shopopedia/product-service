package com.shopopedia.product.controller;

import com.shopopedia.product.dto.ApiResponse;
import com.shopopedia.product.dto.CreateProductRequest;
import com.shopopedia.product.dto.ProductResponse;
import com.shopopedia.product.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ProductResponse> createProduct(@Valid @RequestBody CreateProductRequest request) {

        ProductResponse response = productService.createProduct(request);

        return ApiResponse.success(
                HttpStatus.CREATED.value(),
                "Product created successfully",
                response
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<ProductResponse> getProductById(@PathVariable Long id) {

        ProductResponse response = productService.getProductById(id);

        return ApiResponse.success(
                HttpStatus.OK.value(),
                "Product fetched successfully",
                response
        );
    }

    @GetMapping
    public ApiResponse<List<ProductResponse>> getProducts(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String keyword) {

        List<ProductResponse> response = productService.getProducts(category, keyword);

        return ApiResponse.success(
                HttpStatus.OK.value(),
                "Products fetched successfully",
                response
        );
    }
}