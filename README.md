# ACME Pedidos API

API REST desarrollada con Spring Boot (v3.4.12) y Java 17+. Gestiona la recepción de pedidos en formato JSON, los transforma a mensajería XML (SOAP) y se comunica con un sistema legado de abastecimiento.

## 🚀 Características

* Exposición de API REST documentada con **Swagger/OpenAPI**.
* Transformación de datos **JSON ↔ XML** usando JAXB.
* **Mock Interno** incluido para simular el servicio SOAP externo (autocontenido).
* Ejecución contenerizada con **Docker**.
* Validación de datos de entrada.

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