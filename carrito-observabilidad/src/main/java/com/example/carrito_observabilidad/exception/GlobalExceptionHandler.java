package com.example.carrito_observabilidad.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // Captura el error controlado de negocio (409 Conflict)
    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<String> handleStockException(InsufficientStockException ex) {
        logger.error("ERROR: Fallo de negocio controlado. No hay stock para el producto ID: {}. Detalle: {}", 
                     ex.getProductId(), ex.getMessage(), ex);
        return ResponseEntity.status(HttpStatus.CONFLICT).body("STOCK_INSUFICIENTE");
    }

    // Captura los errores inesperados del sistema (500 Internal Server Error)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleGeneralException(RuntimeException ex) {
        logger.error("ERROR 500: Excepción no controlada detectada: {}", ex.getMessage(), ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error interno del servidor, contacte a soporte.");
    }
}