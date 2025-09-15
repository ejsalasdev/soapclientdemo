# Spring Boot WebFlux SOAP Client Demo

Este proyecto es una aplicación de demostración de Spring Boot WebFlux que actúa como cliente para consumir un servicio web SOAP. Está diseñado para ilustrar cómo integrar un cliente SOAP (que es inherentemente bloqueante) en un entorno reactivo no bloqueante como WebFlux, siguiendo buenas prácticas de separación de responsabilidades.

## Características

*   **Cliente WebFlux Reactivo:** Construido con Spring WebFlux para manejar solicitudes de forma no bloqueante.
*   **Consumo de Servicio SOAP:** Se conecta y consume el servicio SOAP `soapdemo` (disponible en `http://localhost:9980/ws`).
*   **Manejo de Mensajes SOAP:** Utiliza JAXB para la generación de clases a partir del WSDL y para el marshalling/unmarshalling de mensajes SOAP.
*   **Programación Reactiva:** Emplea `Mono` y `Flux` de Project Reactor para manejar las operaciones de forma asíncrona.
*   **Descarga de Operaciones Bloqueantes:** Demuestra cómo descargar las llamadas bloqueantes al servicio SOAP a un pool de hilos dedicado (`Schedulers.boundedElastic()`) para no bloquear el Event Loop de WebFlux.
*   **Separación de Responsabilidades:** Clara distinción entre las clases generadas por JAXB, la lógica del cliente SOAP y los controladores REST de WebFlux.

## Tecnologías Utilizadas

*   Java 21
*   Spring Boot 3.x (WebFlux)
*   Spring Web Services (Cliente)
*   Gradle
*   JAXB
*   Lombok
*   Project Reactor

## Estructura del Proyecto

```
.
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/lab/soapclientdemo/
│   │   │       ├── SoapclientdemoApplication.java # Clase principal de Spring Boot
│   │   │       ├── config/                      # Clases de configuración de Spring
│   │   │       │   └── SoapClientConfig.java    # Configuración del WebServiceTemplate
│   │   │       ├── products/                    # Clases JAXB generadas a partir del WSDL
│   │   │       │   └── Product.java             # (y otras clases de solicitud/respuesta)
│   │   │       ├── soap/                        # Lógica del cliente SOAP
│   │   │       │   └── ProductSoapClient.java   # Encapsula las llamadas al servicio SOAP
│   │   │       └── web/                         # Controladores REST de WebFlux
│   │   │           └── ProductController.java   # Expone la API REST
│   │   └── resources/
│   │       ├── application.yml                  # Configuración de la aplicación (puerto 9981)
│   │       └── wsdl/
│   │           ├── products.wsdl                # Copia del WSDL del servicio SOAP
│   │           └── products.xsd                 # Copia del XSD del servicio SOAP
│   └── test/
└── build.gradle                                 # Configuración de Gradle
```

## Prerrequisitos

*   Java 21
*   Gradle
*   **Servicio SOAP `soapdemo` en ejecución:** Asegúrate de que el servicio `soapdemo` esté corriendo en `http://localhost:9980`. Puedes encontrar el proyecto `soapdemo` en el mismo nivel de directorio que este proyecto.

## Cómo Construir y Ejecutar

1.  **Clonar el repositorio:**
    ```bash
    git clone https://github.com/ejsalasdev/soapclientdemo.git
    cd soapclientdemo
    ```

2.  **Construir el proyecto:**
    Este comando generará las clases JAXB a partir del WSDL/XSD y compilará el proyecto.
    ```bash
    ./gradlew build
    ```

3.  **Ejecutar la aplicación:**
    ```bash
    ./gradlew bootRun
    ```
    La aplicación se iniciará en `http://localhost:9981`.

## Cómo Interactuar con la API REST (Cliente WebFlux)

Una vez que la aplicación `soapclientdemo` esté corriendo (y el servicio `soapdemo` también), puedes interactuar con ella a través de sus endpoints REST.

### 1. Obtener un Producto por ID (GET)

*   **Endpoint:** `/api/products/{id}`

**Ejemplo de `curl`:**

```bash
curl --location 'http://localhost:9981/api/products/1'
```

**Ejemplo de Respuesta JSON:**

```json
{
    "id": 1,
    "name": "Laptop",
    "price": 1200.0
}
```

### 2. Añadir un Producto (POST)

*   **Endpoint:** `/api/products`

**Ejemplo de `curl`:**

```bash
curl --location 'http://localhost:9981/api/products' \
--header 'Content-Type: application/json' \
--data '{ "name": "Monitor Ultrawide", "price": 499.99 }'
```

**Ejemplo de Respuesta JSON:**

```json
{
    "id": 3,
    "name": "Monitor Ultrawide",
    "price": 499.99
}
```
