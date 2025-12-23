📌 API REST de Gestión de Ventas e Inventario

Java 17  · Spring Boot · Arquitectura limpia

Este proyecto consiste en el desarrollo de una API REST escalable para la gestión integral de productos, clientes y ventas de un bazar que necesitaba digitalizar y automatizar sus procesos comerciales.

El backend fue diseñado para ser consumido por aplicaciones Web y Mobile, siguiendo buenas prácticas REST, principios de arquitectura limpia y un enfoque profesional orientado a entornos reales de producción.

🚀 Funcionalidades principales

CRUD completo de Productos, Clientes y Ventas

Gestión de relaciones entre entidades usando JPA / Hibernate

Endpoints avanzados para análisis de negocio:

Productos con bajo stock

Productos asociados a una venta específica

Monto total y cantidad de ventas por fecha

Consulta de la venta con mayor monto mediante DTO especializado

🧩 Arquitectura y buenas prácticas

Implementación del patrón DTO para desacoplar el modelo de datos

Uso de Builders para la creación de objetos complejos

Mappers para conversión Entidad ↔ DTO

Manejo de excepciones personalizadas con controlador global

Uso de ResponseEntity para respuestas HTTP claras y consistentes

Código estructurado siguiendo principios de Clean Architecture

🛠️ Tecnologías utilizadas

Java

Spring Boot

Spring Data JPA

Hibernate

REST API

Maven

Postman

🎯 Objetivo del proyecto

Simular un backend real de nivel profesional, aplicando patrones de diseño, arquitectura limpia y prácticas utilizadas en proyectos empresariales, como parte de una formación en desarrollo backend con Spring Boot.
