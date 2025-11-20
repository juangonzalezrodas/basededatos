# Sistema de Gestión de Club de Lectura - API REST

## 📖 Descripción
API REST desarrollada con Spring Boot y MongoDB para la gestión de un club de lectura comunitario.

## 🛠️ Tecnologías
- **Java 17**
- **Spring Boot 3.x**
- **MongoDB Atlas** (Base de datos en la nube)
- **Maven**
- **Lombok**

## 🗂️ Estructura del Proyecto

## 🚀 Endpoints Disponibles

### Usuarios
- `GET /api/usuarios` - Listar todos los usuarios
- `POST /api/usuarios` - Crear usuario
- `GET /api/usuarios/{id}` - Obtener usuario por ID
- `PUT /api/usuarios/{id}` - Actualizar usuario
- `DELETE /api/usuarios/{id}` - Eliminar usuario

### Libros
- `GET /api/libros` - Listar todos los libros
- `POST /api/libros` - Crear libro
- `GET /api/libros/{id}` - Obtener libro por ID

### Reuniones
- `GET /api/reuniones` - Listar reuniones
- `POST /api/reuniones` - Crear reunión

### Reseñas
- `GET /api/resenias` - Listar reseñas
- `POST /api/resenias` - Crear reseña

### Y más...
- Comentarios, Retos, Foros, Inscripciones, Propuestas, Mensajes

## 🔧 Configuración

1. Clonar el proyecto
2. Configurar MongoDB Atlas en `application.properties`
3. Ejecutar: `./mvnw spring-boot:run`
4. La API estará en: `http://localhost:8080`

## 📊 Base de Datos
- **MongoDB Atlas** - Base de datos en la nube
- **Colecciones:** usuarios, libros, reuniones, reseñas, comentarios, retos, foros, inscripciones, propuestas, mensajes

## 👥 Integrantes
- Juan Camilo Gonzalez
- Juan Felipe Castellanos
- Santiago Melo Herrera