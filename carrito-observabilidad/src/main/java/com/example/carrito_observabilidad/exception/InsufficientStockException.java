package com.example.carrito_observabilidad.exception;

public class InsufficientStockException extends RuntimeException {
    private final Long productId;

    public InsufficientStockException(Long productId, String message) {
        super(message);
        this.productId = productId;
    }

    public Long getProductId() {
        return productId;
    }
}