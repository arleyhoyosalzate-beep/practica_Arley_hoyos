# Reto Técnico Fullstack - Órdenes de Inventario

## Objetivo

Este ejercicio está diseñado para una entrevista en vivo de 40 minutos. El candidato recibe un proyecto base funcional, pero con comportamientos incompletos e incorrectos. El objetivo es validar lógica de programación, conocimiento de Spring Boot, conocimiento de Angular, capacidad de depuración y comunicación mientras comparte pantalla.

## Stack

- Backend: Java 17+, Spring Boot 3.5.x, Maven
- Frontend: Angular 18.x, componentes standalone, formularios reactivos
- Persistencia: solo en memoria
- Pruebas unitarias: bonus opcional

## Contexto de negocio

La aplicación gestiona un pequeño inventario de productos y permite crear órdenes de compra.

Un producto tiene:

- id
- nombre
- categoría
- precio unitario
- stock

Una orden tiene:

- id
- fecha de creación
- ítems
- total

## Tarea del candidato

Tienes 40 minutos para corregir y completar la implementación actual.

### Comportamiento requerido

1. La búsqueda de productos debe filtrar productos por nombre o categoría, sin distinguir entre mayúsculas y minúsculas.
2. La creación de una orden debe validar que:
   - cada producto solicitado exista
   - cada cantidad solicitada sea mayor que cero
   - exista suficiente stock para cada ítem
3. La creación de una orden debe calcular correctamente el total como `precioUnitario * cantidad` para cada ítem.
4. La creación de una orden debe descontar el stock del producto después de crear una orden exitosamente.
5. La búsqueda de productos en Angular debe llamar al backend usando el parámetro de búsqueda.
6. El formulario de órdenes en Angular debe llamar al endpoint correcto del backend.
7. La interfaz debe mostrar un mensaje de error útil cuando el backend rechace una orden.

### Bonus

- Agregar o completar una prueba backend para el flujo de creación de órdenes.
- Agregar una pequeña mejora en el frontend que ayude al usuario a entender el estado actual después de crear una orden.
- Mejorar la calidad del código sin sobrediseñar la solución.

## API esperada

### Obtener productos

```http
GET http://localhost:8080/api/products
GET http://localhost:8080/api/products?search=coffee
```

### Crear orden

```http
POST http://localhost:8080/api/orders
Content-Type: application/json

{
  "items": [
    { "productId": 1, "quantity": 2 }
  ]
}
```

### Listar órdenes

```http
GET http://localhost:8080/api/orders
```

## Cómo ejecutar

### Backend

```bash
cd backend
mvn spring-boot:run
```

El backend se ejecuta en el puerto `8080`.

### Frontend

```bash
cd frontend
npm install
npm start
```

El frontend se ejecuta en el puerto `4200`.

