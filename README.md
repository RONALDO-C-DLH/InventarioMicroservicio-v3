# Inventario Agrícola V2 – Proyecto Completo

Este repositorio contiene la implementación completa del **segundo taller de microservicios**, en el que se solicita exponer un CRUD para un objeto de dominio (una **Semilla**) con **arquitectura hexagonal**, persistencia en memoria y un **cliente en otro lenguaje** distinto a Java. Además se suministra una colección de Postman para probar la API.

## Estructura del proyecto

```
project/
├─ backend/                # Microservicio Spring Boot con arquitectura hexagonal
│   ├─ pom.xml            # Configuración Maven
│   └─ src/main/java      # Código fuente (dominio, puertos, adaptadores)
├─ client/                 # Cliente de escritorio en Python con Tkinter
│   └─ main.py            # Código del cliente
├─ postman_collection.json # Colección para probar la API con Postman
└─ README.md               # Este documento
```

### Backend (Spring Boot)

La carpeta `backend/` es un proyecto Maven con Spring Boot y Java 17 que sigue la estructura hexagonal:

- **Dominio:** paquete `com.unibague.inventario.domain` con la entidad `Semilla`, puertos (`SemillaRepository`) y casos de uso (`CreateSemillaService`, `GetSemillaService`, etc.).
- **Adaptadores:**
  - **inmemory** contiene `InMemorySemillaRepository`, que implementa el puerto de persistencia usando un `ConcurrentHashMap`.
  - **rest** expone un controlador REST (`SemillaController`) y define los DTOs (`SemillaRequest`, `SemillaResponse`), mapeador y un manejador global de excepciones (`RestExceptionHandler`).
- **Arranque:** `InventarioApplication` es la clase principal. Utiliza `CommandLineRunner` para precargar dos semillas de ejemplo.

#### Endpoints principales

| Método | Ruta                                      | Descripción                                                                                      |
|-------:|--------------------------------------------|--------------------------------------------------------------------------------------------------|
| POST   | `/api/v1/semillas`                         | Crea una nueva semilla. Espera un JSON con los campos definidos en `SemillaRequest`.           |
| GET    | `/api/v1/semillas/{codigo}`                | Devuelve la semilla con el código indicado.                                                     |
| PUT    | `/api/v1/semillas/{codigo}`                | Actualiza la semilla cuyo código coincide con el del cuerpo de la solicitud.                    |
| DELETE | `/api/v1/semillas/{codigo}`                | Elimina la semilla indicada. Devuelve `204 No Content` en caso de éxito.                       |
| GET    | `/api/v1/semillas`                         | Lista todas las semillas o aplica filtros: `tipo`, `germinacionMin`, `desde`, `hasta`.         |

Las respuestas de error siguen un formato homogéneo con las claves `timestamp`, `status`, `error` y `message`.

#### Requisitos para el backend

* **Java 17**
* **Maven 3.8+**

Para construir y ejecutar el microservicio:

```bash
cd backend
mvn clean package        # Construye el JAR (sin tests)

# O bien, puedes ejecutarlo directamente con Spring Boot
mvn spring-boot:run

# También puedes lanzar el JAR resultante (si lo has empaquetado previamente)
java -jar target/inventario-microservice-0.0.1-SNAPSHOT.jar
```

Por defecto el servidor queda disponible en `http://localhost:8080`. Puedes modificar el puerto agregando `--server.port=puerto` al ejecutar.

### Cliente (Python + Tkinter)

El cliente de escritorio se encuentra en `client/main.py`. Está desarrollado con **Tkinter** y utiliza la biblioteca **requests** para consumir la API. Se proporcionan cinco ventanas (Crear, Buscar, Actualizar, Eliminar y Listar) y un cuadro de diálogo “Acerca de…”.

#### Requisitos para el cliente

* **Python 3.8+**
* **pip**

Para instalar la dependencia necesaria y ejecutar el cliente:

```bash
cd client
pip install requests
python main.py
```

Asegúrate de que el microservicio esté ejecutándose en `localhost:8080` antes de abrir el cliente. Si el servidor corre en otra URL o puerto, ajusta la constante `BASE_URL` al principio de `main.py`.

### Colección de Postman

El archivo `postman_collection.json` contiene una colección con los cinco requests básicos (Crear, Obtener, Actualizar, Eliminar y Listar semillas). Está parametrizada con la variable de entorno `base_url`. Para usarla:

1. Importa `postman_collection.json` en Postman.
2. Crea un Environment llamado por ejemplo “Inventario” y define la variable `base_url` con valor `http://localhost:8080`.
3. Ejecuta cada request y verifica los códigos de estado y la estructura de las respuestas.

### Créditos

Este proyecto fue elaborado como solución integral para el segundo taller de microservicios de la asignatura Arquitectura de Software. Implementa un microservicio Java con arquitectura hexagonal, una interfaz gráfica en Python, pruebas con Postman y una colección de ejemplo. Todos los componentes se entregan listos para ser ejecutados y evaluados.
