# ACME Pedidos API

API REST desarrollada con Spring Boot para la gestión del ciclo de abastecimiento de pedidos. El servicio recibe solicitudes en formato JSON, las valida, las transforma a mensajería XML (SOAP) y se comunica con un sistema externo de gestión de pedidos.

## 🚀 Características Principales

* **Arquitectura Limpia:** Separación de responsabilidades usando DTOs, Servicios e Interfaces.
* **Transformación de Datos:** Conversión bidireccional JSON ↔ XML utilizando JAXB.
* **Validación:** Reglas de negocio estrictas (JSR-380) con manejo global de excepciones.
* **Integración SOAP:** Cliente HTTP robusto para comunicación con servicios Legacy.
* **Mock Server Interno:** Incluye un controlador simulador para pruebas locales sin dependencias externas.
* **Docker Ready:** Configuración completa con `Dockerfile` y `docker-compose`.
* **Documentación API:** Swagger UI / OpenAPI 3.0.

## 📋 Requisitos Previos

* Docker Desktop (para ejecutar con contenedores).
* Java 17+ y Maven (si se desea ejecutar localmente sin Docker).
## 🏗 Arquitectura del Sistema

```mermaid
graph TD
    Client([Cliente REST / Postman]) -->|JSON POST| Controller[PedidoController]
    Controller -->|DTO| Service[PedidoService]
    
    subgraph "Capa de Negocio y Transformación"
    Service -->|Request DTO| Transform[TransformacionService]
    Transform -->|XML String| Service
    end
    
    Service -->|XML String| SoapClient[EnvioPedidoClient]
    
    subgraph "Integración Externa"
    SoapClient -->|HTTP POST XML| ExternalService((Mock / SOAP Service))
    ExternalService -->|Respuesta XML| SoapClient
    end
    
    SoapClient -->|XML String| Service
    Service -->|XML String| Transform
    Transform -->|Response DTO| Service
    Service -->|JSON Response| Controller
    Controller -->|JSON| Client
```
## ⚙️ Configuración del Endpoint Externo

La aplicación se conecta a un servicio externo SOAP. Esta URL es configurable en el archivo `src/main/resources/application.properties`.


```properties
# Opción A: Usar el Mock interno (Por defecto, ideal para pruebas locales)
acme.mocky.url=http://localhost:8080/mock/soap-service

# Opción B: Usar un servicio real o externo (Mocky.io, AWS, etc.)
# acme.mocky.url=[https://tu-servicio-soap-real.com/api](https://tu-servicio-soap-real.com/api)