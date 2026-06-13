package com.example.carrito_observabilidad.dto;

public class ItemRequest {
    private Long productId;
    private Integer cantidad;

    // Constructores
    public ItemRequest() {}
    public ItemRequest(Long productId, Integer cantidad) {
        this.productId = productId;
        this.cantidad = cantidad;
    }

    // Getters y Setters
    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }

    @Override
    public String toString() {
        return "ItemRequest{productId=" + productId + ", cantidad=" + cantidad + "}";
    }
}