# Foro Hub API - Challenge Alura

## Descripción
API REST desarrollada con Spring Boot para la gestión de tópicos de un foro. Permite realizar operaciones CRUD (Create, Read, Update, Delete) sobre tópicos, con autenticación JWT y documentación con Swagger.

## Funcionalidades Implementadas

### ✅ CRUD de Tópicos
- **POST /topicos** - Crear un nuevo tópico
- **GET /topicos** - Listar todos los tópicos con paginación
- **GET /topicos/{id}** - Obtener un tópico específico
- **PUT /topicos/{id}** - Actualizar un tópico (solo el autor)
- **DELETE /topicos/{id}** - Eliminar un tópico (solo el autor)

### ✅ Autenticación y Autorización
- **POST /login** - Autenticación con JWT
- Seguridad implementada con Spring Security
- Solo usuarios autenticados pueden acceder a los endpoints

### ✅ Validaciones de Negocio
- No se permiten tópicos duplicados (mismo título y mensaje)
- Solo el autor puede modificar o eliminar sus tópicos
- Validación de campos obligatorios

### ✅ Base de Datos
- MariaDB con JPA/Hibernate
- Migraciones con Flyway
- Relaciones entre entidades bien definidas

### ✅ Documentación
- Swagger UI disponible en `/swagger-ui.html`
- Documentación automática de todos los endpoints

## Estructura del Proyecto

```
src/main/java/com/atapia/AluraSpringChallenge/
├── entity/          # Entidades JPA
├── repository/      # Repositorios Spring Data
├── controller/      # Controladores REST
├── service/         # Servicios de negocio
├── dto/            # Data Transfer Objects
└── config/         # Configuraciones
```

## Tecnologías Utilizadas

- **Spring Boot 3.5.4**
- **Spring Security** - Autenticación y autorización
- **Spring Data JPA** - Persistencia de datos
- **MariaDB** - Base de datos
- **Flyway** - Migraciones de BD
- **JWT** - Tokens de autenticación
- **Swagger/OpenAPI** - Documentación
- **Lombok** - Reducción de código boilerplate
- **Bean Validation** - Validaciones

## Configuración

### Variables de Entorno

El proyecto utiliza un archivo `.env` para manejar las configuraciones sensibles. Las variables disponibles son:

| Variable | Descripción | Valor por defecto |
|----------|-------------|-------------------|
| `DB_HOST` | Host de la base de datos | localhost |
| `DB_PORT` | Puerto de MariaDB | 3306 |
| `DB_NAME` | Nombre de la base de datos | foro_hub |
| `DB_USERNAME` | Usuario de MariaDB | root |
| `DB_PASSWORD` | Contraseña de MariaDB | - |
| `JWT_SECRET` | Clave secreta para JWT | - |
| `APP_PORT` | Puerto de la aplicación | 8080 |

### Configuración y Ejecución

### Prerequisitos
- Java 23
- MariaDB Server
- Maven

### Pasos para ejecutar

1. **Clonar el repositorio**
```bash
git clone <repository-url>
cd AluraSpringChallenge
```

2. **Configurar variables de entorno**
   - Copia el archivo `.env.example` a `.env`
   - Actualiza las credenciales en el archivo `.env` según tu configuración:
   ```bash
   cp .env.example .env
   ```
   - Edita el archivo `.env` con tus credenciales de MariaDB

3. **Configurar la base de datos**
   - Asegúrate de que MariaDB esté ejecutándose
   - La base de datos `foro_hub` se creará automáticamente

4. **Ejecutar la aplicación**
```bash
./mvnw spring-boot:run
```

4. **Acceder a la documentación**
   - Swagger UI: http://localhost:8080/swagger-ui.html

## Uso de la API

### 1. Autenticación
Primero debes autenticarte para obtener el token JWT:

```bash
POST /login
Content-Type: application/json

{
  "correoElectronico": "admin@email.com",
  "contrasena": "123456"
}
```

### 2. Usar el token en las peticiones
Incluir el token en el header Authorization:
```
Authorization: Bearer <tu-jwt-token>
```

### 3. Crear un tópico
```bash
POST /topicos
Authorization: Bearer <token>
Content-Type: application/json

{
  "titulo": "Mi primer tópico",
  "mensaje": "Este es el contenido del tópico",
  "cursoId": 1
}
```

## Usuarios de Prueba

La aplicación incluye usuarios predefinidos para testing:

- **Admin**: admin@email.com / 123456 (Perfil: ADMIN)
- **Usuario**: juan@email.com / 123456 (Perfil: USUARIO)

## Cursos Disponibles

- Spring Boot (ID: 1)
- Java (ID: 2)
- React (ID: 3)
- MySQL (ID: 4)

## Modelo de Datos

### Entidades Principales
- **Usuario** - Información del usuario y credenciales
- **Topico** - Tópicos del foro con título, mensaje, autor y curso
- **Respuesta** - Respuestas a los tópicos
- **Curso** - Cursos disponibles
- **Perfil** - Roles de usuario (ADMIN, USUARIO)

### Estados de Tópico
- NO_RESPONDIDO
- NO_SOLUCIONADO
- SOLUCIONADO
- CERRADO

## Características Destacadas

### Seguridad
- Autenticación JWT
- Endpoints protegidos
- Autorización por roles
- Validación de propiedad (solo el autor puede modificar sus tópicos)

### API REST
- Seguimiento de buenas prácticas REST
- Códigos de estado HTTP apropiados
- Paginación en listados
- Filtros por curso y año

### Validaciones
- No duplicación de tópicos
- Campos obligatorios
- Formato de email válido
- Mensajes de error descriptivos

### Documentación
- Swagger UI interactivo
- Esquemas de autenticación documentados
- Ejemplos de uso

## Próximas Mejoras

- [ ] Implementar endpoints para respuestas
- [ ] Añadir filtros avanzados
- [ ] Implementar notificaciones
- [ ] Tests unitarios y de integración
- [ ] Deploy en contenedores Docker

---

**Desarrollado como parte del Challenge Backend de Alura Latam**
