# Carrito Observabilidad (Spring Boot & Java 21)

Este proyecto es una aplicación de simulación de carrito de compras construida sobre **Spring Boot 4.1.0** y **Java 21**. Está diseñada para ilustrar patrones de observabilidad, manejo de excepciones global y pruebas automatizadas en servicios web.

## Características

El endpoint principal de la aplicación es:
`POST http://localhost:8080/api/carrito/agregar`

Recibe un cuerpo en formato JSON con la siguiente estructura:
```json
{
  "productId": 1,
  "cantidad": 5
}
```

### Casos de Uso y Comportamientos Simulados

1. **Caso de Éxito**:
   * Si el `productId` es impar y la `cantidad` es menor o igual a `10`.
   * Retorna: `200 OK` con el mensaje `Producto agregado al carrito con éxito.`
2. **Caso de Stock Insuficiente**:
   * Si la `cantidad` es mayor a `10` (stock límite simulado).
   * Registra un log de nivel `WARN`.
   * Retorna: `409 Conflict` con el cuerpo `STOCK_INSUFICIENTE`.
3. **Caso de Falla Inesperada (Desafío "Cliente Fantasma")**:
   * Si el `productId` es par.
   * Lanza una excepción inesperada, la cual es capturada por el manejador global de excepciones (`GlobalExceptionHandler`).
   * Registra un log de nivel `ERROR` con la traza completa.
   * Retorna: `500 Internal Server Error` con el cuerpo `Error interno del servidor, contacte a soporte.`

---

## Requisitos Previos

* **Java 21** o superior.
* **Apache Maven** (incluido mediante el wrapper `./mvnw`).

---

## Cómo Ejecutar y Probar

### 1. Ejecutar las Pruebas Automatizadas
Para correr el conjunto de pruebas de integración (`MockMvc`) que validan todos los códigos HTTP y comportamientos del controlador:
```bash
./mvnw clean test
```

### 2. Levantar la Aplicación
Para iniciar el servidor local en el puerto `8080`:
```bash
./mvnw spring-boot:run
```
*(También se puede iniciar o depurar de forma directa haciendo clic en "Run" desde la clase principal `CarritoObservabilidadApplication` en Visual Studio Code)*

### 3. Probar los Endpoints
Se incluye un archivo integrado **[api-requests.http](api-requests.http)** en el proyecto. 
Para usarlo:
1. Instalá la extensión **REST Client** en Visual Studio Code.
2. Abrí `api-requests.http`.
3. Hacé clic en el botón flotante **`Send Request`** que aparece sobre cualquiera de las peticiones para enviarla y ver el resultado.

---

## Estructura del Código

* **`controller`**: Contiene `CarritoController` que expone los endpoints HTTP.
* **`dto`**: Define la clase de transferencia de datos `ItemRequest`.
* **`service`**: Contiene la lógica de negocio y validación en `CarritoService`.
* **`exception`**: Contiene las excepciones personalizadas (`InsufficientStockException`) y el interceptor de errores (`GlobalExceptionHandler`).
