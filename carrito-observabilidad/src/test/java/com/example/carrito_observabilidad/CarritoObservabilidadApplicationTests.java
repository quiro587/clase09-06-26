package com.example.carrito_observabilidad;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

@SpringBootTest
@AutoConfigureMockMvc
class CarritoObservabilidadApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void testAgregarProductoExito() throws Exception {
		// ID impar = 1 (no lanza error 500)
		// Cantidad = 5 (stock disponible es 10, por ende <= 10 es éxito)
		String body = "{\"productId\": 1, \"cantidad\": 5}";
		mockMvc.perform(post("/api/carrito/agregar")
				.contentType(MediaType.APPLICATION_JSON)
				.content(body))
				.andExpect(status().isOk())
				.andExpect(content().string("Producto agregado al carrito con éxito."));
	}

	@Test
	void testAgregarProductoStockInsuficiente() throws Exception {
		// ID impar = 3 (no lanza error 500)
		// Cantidad = 12 (stock disponible es 10, por ende > 10 lanza InsufficientStockException que es capturada y retorna 409 CONFLICT)
		String body = "{\"productId\": 3, \"cantidad\": 12}";
		mockMvc.perform(post("/api/carrito/agregar")
				.contentType(MediaType.APPLICATION_JSON)
				.content(body))
				.andExpect(status().isConflict())
				.andExpect(content().string("STOCK_INSUFICIENTE"));
	}

	@Test
	void testAgregarProductoErrorInesperado() throws Exception {
		// ID par = 2 (lanza RuntimeException en el service, capturada por GlobalExceptionHandler que retorna 500)
		String body = "{\"productId\": 2, \"cantidad\": 5}";
		mockMvc.perform(post("/api/carrito/agregar")
				.contentType(MediaType.APPLICATION_JSON)
				.content(body))
				.andExpect(status().isInternalServerError())
				.andExpect(content().string("Error interno del servidor, contacte a soporte."));
	}
}
