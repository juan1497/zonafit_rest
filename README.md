# ZonaFit REST API

Una API REST desarrollada con Spring Boot para la gestión de clientes de un gimnasio ficticio llamado ZonaFit. Este proyecto demuestra las mejores prácticas en el desarrollo de aplicaciones Java empresariales, incluyendo operaciones CRUD, validación de datos, manejo de excepciones y mapeo de objetos.

## 🚀 Características

- **Operaciones CRUD completas**: Crear, leer, actualizar y eliminar clientes.
- **Paginación y ordenamiento**: Soporte para consultas paginadas de clientes.
- **Validación de datos**: Validaciones automáticas en los DTOs usando Bean Validation.
- **Manejo de excepciones global**: Respuestas de error consistentes y centralizadas.
- **Mapeo de objetos**: Uso de MapStruct para conversión entre entidades y DTOs.
- **Logging estructurado**: Logs detallados para seguimiento de operaciones.
- **CORS habilitado**: Configurado para permitir solicitudes desde cualquier origen.

## 🛠 Tecnologías Utilizadas

- **Java 21**: Lenguaje de programación principal.
- **Spring Boot 4.0.3**: Framework para desarrollo de aplicaciones Java.
- **Spring Data JPA**: Para acceso a datos y operaciones de base de datos.
- **PostgreSQL**: Base de datos relacional.
- **Docker & Docker Compose**: Para contenerización de la base de datos.
- **Lombok**: Para reducción de código boilerplate.
- **MapStruct**: Para mapeo automático entre entidades y DTOs.
- **Spring Validation**: Para validación de entrada de datos.
- **Maven**: Gestión de dependencias y construcción del proyecto.

## 📋 Requisitos Previos

- **Java 21** o superior instalado.
- **Maven 3.6+** para gestión de dependencias.
- **Docker y Docker Compose** (opcional, recomendado para desarrollo con base de datos contenerizada).
- **PostgreSQL** corriendo en localhost:5432 con una base de datos llamada `zonafit_db` (si no usas Docker).

## ⚙️ Instalación y Configuración

1. **Clonar el repositorio**:

   ```bash
   git clone https://github.com/juan1497/zonafit_rest.git
   cd zonafit_rest
   ```

2. **Configurar la base de datos** (elige una opción):

   **Opción A: Usando Docker Compose (recomendado para desarrollo)**:

   ```bash
   docker-compose up -d
   ```

   Esto iniciará PostgreSQL en un contenedor con la configuración necesaria.

   **Opción B: PostgreSQL local**:
   - Instalar PostgreSQL y crear una base de datos llamada `zonafit_db` con usuario `prueba` y contraseña `1234`.

3. **Construir el proyecto**:

   ```bash
   mvn clean install
   ```

4. **Ejecutar la aplicación**:

   ```bash
   mvn spring-boot:run
   ```

   La aplicación estará disponible en `http://localhost:8080`.

## 📖 Uso

### Endpoints de la API

La API expone los siguientes endpoints bajo el prefijo `/zonafit/clientes`:

#### Obtener todos los clientes (con paginación)

- **GET** `/zonafit/clientes?page=0&size=10&sort=nombre,asc`
- **Respuesta**: Lista paginada de clientes en formato DTO.

#### Obtener cliente por ID

- **GET** `/zonafit/clientes/{id}`
- **Parámetros**: `id` (Long, positivo)
- **Respuesta**: Detalles del cliente o error 404 si no existe.

#### Crear nuevo cliente

- **POST** `/zonafit/clientes`
- **Cuerpo**: JSON con `nombre`, `apellido`, `membresia` (todos requeridos).
- **Respuesta**: Cliente creado con código 201.

#### Actualizar cliente

- **PUT** `/zonafit/clientes/{id}`
- **Parámetros**: `id` (Long, positivo)
- **Cuerpo**: JSON con campos a actualizar.
- **Respuesta**: Cliente actualizado o error 404 si no existe.

#### Eliminar cliente

- **DELETE** `/zonafit/clientes/{id}`
- **Parámetros**: `id` (Long, positivo)
- **Respuesta**: Código 204 si eliminado, o error 404 si no existe.

### Ejemplos de Uso

#### Crear un cliente

```bash
curl -X POST http://localhost:8080/zonafit/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Juan",
    "apellido": "Pérez",
    "membresia": "Premium"
  }'
```

#### Obtener clientes paginados

```bash
curl -X GET "http://localhost:8080/zonafit/clientes?page=0&size=5&sort=apellido,asc"
```

## 🏗 Arquitectura del Proyecto

```
src/main/java/com/zonafit_rest/zonafit_rest/
├── controlador/          # Controladores REST
├── dto/                  # Objetos de Transferencia de Datos
├── excepciones/          # Manejo de excepciones personalizadas
├── mapper/               # Mapeadores MapStruct
├── modelo/               # Entidades JPA
├── repositorio/          # Interfaces de repositorio
└── servicio/             # Lógica de negocio
```

- **Controlador**: Maneja las solicitudes HTTP y respuestas.
- **Servicio**: Contiene la lógica de negocio.
- **Repositorio**: Interfaz con la base de datos usando Spring Data JPA.
- **Modelo**: Entidades JPA que representan las tablas de la base de datos.
- **DTO**: Objetos para transferencia de datos, sin exponer entidades directamente.
- **Mapper**: Convierte entre entidades y DTOs.
- **Excepciones**: Manejo centralizado de errores.

## 🐳 Notas sobre Docker

Si usas Docker Compose para la base de datos, puedes detener el contenedor con:

```bash
docker-compose down
```

_Este proyecto es ideal para aprender Spring Boot y buenas prácticas de desarrollo Java. ¡Siéntete libre de explorar y modificar el código!_
