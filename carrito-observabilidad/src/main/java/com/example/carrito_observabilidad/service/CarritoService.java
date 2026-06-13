package com.example.carrito_observabilidad.service;

import com.example.carrito_observabilidad.exception.InsufficientStockException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CarritoService {
    private static final Logger logger = LoggerFactory.getLogger(CarritoService.class);

    public void agregarProducto(Long productId, Integer cantidad) {
        // Desafío 2: El "Cliente Fantasma" (Error inesperado 500 si el ID es par)
        if (productId % 2 == 0) {
            throw new RuntimeException("Falla inesperada en el cálculo del carrito.");
        }

        // Lógica del Desafío 1: Validar stock (Simulamos que el stock máximo es 10)
        int stockDisponible = 10;
        if (cantidad > stockDisponible) {
            logger.warn("WARN: Intento de agregar {} unidades del producto {}. Stock insuficiente (Disponible: {}).", 
                        cantidad, productId, stockDisponible);
            throw new InsufficientStockException(productId, "STOCK_INSUFICIENTE");
        }
    }
}