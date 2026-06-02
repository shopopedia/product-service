package com.example.product.service;

/**
 * Compatibility launcher for older run configurations that still reference the
 * legacy fully qualified class name.
 */
public final class ProductServiceApplication {

    private ProductServiceApplication() {
    }

    public static void main(String[] args) {
        com.shopopedia.product.ProductServiceApplication.main(args);
    }
}
