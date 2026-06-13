package com.example.carrito_observabilidad.controller;

import com.example.carrito_observabilidad.dto.ItemRequest;
import com.example.carrito_observabilidad.service.CarritoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrito")
public class CarritoController {
    private static final Logger logger = LoggerFactory.getLogger(CarritoController.class);

    @Autowired
    private CarritoService service;

    @PostMapping("/agregar")
    public ResponseEntity<String> agregar(@RequestBody ItemRequest request) {
        // Log INFO obligatorio de trazabilidad de entrada
        logger.info("INFO: Petición recibida en Controller. Producto ID: {}, Cantidad: {}", 
                    request.getProductId(), request.getCantidad());

        service.agregarProducto(request.getProductId(), request.getCantidad());
        return ResponseEntity.ok("Producto agregado al carrito con éxito.");
    }
}