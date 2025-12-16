# Sistema de Pizzería 🍕

Sistema de gestión de pizzería desarrollado con Spring Boot que permite gestionar pizzas y promociones.

## 📋 Características

- **Gestión de Pizzas**: CRUD completo para pizzas con nombre, descripción, precio y foto
- **Gestión de Promociones**: CRUD completo para promociones con descuentos y vigencia
- **APIs REST**: Endpoints bien estructurados para interacción con el sistema
- **Base de datos PostgreSQL**: Persistencia de datos con JPA/Hibernate
- **Preparado para autenticación**: Estructura lista para agregar roles de admin y usuario público

## 🏗️ Arquitectura

El proyecto sigue una arquitectura en capas:

```
src/main/java/com/pizzeria/
├── modelo/           # Entidades JPA
├── repositorio/      # Interfaces de acceso a datos
├── servicio/         # Lógica de negocio
├── controller/       # Controladores REST
├── dto/              # Objetos de transferencia de datos
└── exception/        # Manejo de excepciones
```

## 📦 Modelos

### Pizza
- `id`: Identificador único
- `nombre`: Nombre de la pizza
- `descripcion`: Descripción de los ingredientes
- `precio`: Precio de la pizza
- `urlFoto`: URL de la imagen de la pizza
- `disponible`: Si está disponible o no

### Promoción
- `id`: Identificador único
- `nombre`: Nombre de la promoción
- `descripcion`: Descripción de la promoción
- `descuentoPorcentaje`: Porcentaje de descuento
- `fechaInicio`: Fecha de inicio de vigencia
- `fechaFin`: Fecha de fin de vigencia
- `activa`: Si está activa o no
- `urlFoto`: URL de la imagen de la promoción

## 🔌 Endpoints API

### Pizzas (`/api/pizzas`)

#### Endpoints Públicos
- `GET /api/pizzas` - Obtener todas las pizzas
- `GET /api/pizzas/disponibles` - Obtener pizzas disponibles
- `GET /api/pizzas/{id}` - Obtener pizza por ID
- `GET /api/pizzas/buscar?nombre=XXX` - Buscar pizzas por nombre

#### Endpoints de Administrador (sin autenticación por ahora)
- `POST /api/pizzas` - Crear una nueva pizza
- `PUT /api/pizzas/{id}` - Actualizar pizza completa
- `PATCH /api/pizzas/{id}/precio` - Actualizar solo el precio
- `PATCH /api/pizzas/{id}/disponibilidad` - Cambiar disponibilidad
- `DELETE /api/pizzas/{id}` - Eliminar pizza

### Promociones (`/api/promociones`)

#### Endpoints Públicos
- `GET /api/promociones` - Obtener todas las promociones
- `GET /api/promociones/activas` - Obtener promociones activas
- `GET /api/promociones/vigentes` - Obtener promociones vigentes (dentro del rango de fechas)
- `GET /api/promociones/{id}` - Obtener promoción por ID

#### Endpoints de Administrador (sin autenticación por ahora)
- `POST /api/promociones` - Crear una nueva promoción
- `PUT /api/promociones/{id}` - Actualizar promoción completa
- `PATCH /api/promociones/{id}/estado` - Cambiar estado activo/inactivo
- `DELETE /api/promociones/{id}` - Eliminar promoción

## ⚙️ Configuración

### Base de Datos

Configurar en `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/pizzeria_db
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### Crear la base de datos

```sql
CREATE DATABASE pizzeria_db;
```

## 🚀 Ejecución

1. Asegurarse de tener PostgreSQL ejecutándose
2. Crear la base de datos `pizzeria_db`
3. Ejecutar el proyecto:

```bash
./mvnw spring-boot:run
```

O en Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

## 📝 Ejemplos de Uso

### Crear una Pizza

```json
POST /api/pizzas
{
  "nombre": "Margarita",
  "descripcion": "Salsa de tomate, mozzarella, albahaca fresca, aceite de oliva",
  "precio": 12.99,
  "urlFoto": "https://ejemplo.com/margarita.jpg",
  "disponible": true
}
```

### Actualizar Precio

```json
PATCH /api/pizzas/1/precio
{
  "precio": 14.99
}
```

### Crear una Promoción

```json
POST /api/promociones
{
  "nombre": "2x1 en Pizzas",
  "descripcion": "Lleva 2 pizzas y paga solo 1",
  "descuentoPorcentaje": 50.0,
  "fechaInicio": "2025-12-16",
  "fechaFin": "2025-12-31",
  "activa": true,
  "urlFoto": "https://ejemplo.com/promo-2x1.jpg"
}
```

## 🔐 Extensión con Autenticación (Próximos Pasos)

El sistema está preparado para agregar autenticación con Spring Security. Para implementarlo:

### 1. Agregar dependencias en `pom.xml`:

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.11.5</version>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>0.11.5</version>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-jackson</artifactId>
    <version>0.11.5</version>
</dependency>
```

### 2. Crear el modelo de Usuario con roles:

```java
@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String username;
    private String password;
    
    @Enumerated(EnumType.STRING)
    private Rol rol; // ADMIN o PUBLICO
}
```

### 3. Proteger los endpoints en SecurityConfig:

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) {
        http
            .authorizeHttpRequests(auth -> auth
                // Públicos
                .requestMatchers("/api/pizzas", "/api/pizzas/disponibles").permitAll()
                .requestMatchers("/api/promociones/activas", "/api/promociones/vigentes").permitAll()
                
                // Solo Admin
                .requestMatchers(HttpMethod.POST, "/api/pizzas/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/pizzas/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PATCH, "/api/pizzas/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/pizzas/**").hasRole("ADMIN")
                .requestMatchers("/api/promociones/**").hasRole("ADMIN")
                
                .anyRequest().authenticated()
            )
            .csrf().disable();
        
        return http.build();
    }
}
```

### Roles sugeridos:

- **ADMIN**: 
  - Crear, actualizar y eliminar pizzas
  - Modificar precios
  - Crear, actualizar y eliminar promociones
  
- **PUBLICO**: 
  - Ver pizzas disponibles
  - Ver promociones vigentes
  - Buscar pizzas

## 🛠️ Tecnologías

- Java 21
- Spring Boot 4.0.0
- Spring Data JPA
- PostgreSQL
- Lombok
- Maven

## 📄 Licencia

Este proyecto está disponible para uso educativo y comercial.

