# Spendy — Backend

API REST para el sistema de gestión de gastos personales, construida con Spring Boot 3 + H2 (base de datos en memoria).

## Requisitos

- Java 21+
- Maven 3.8+

## Correr el proyecto

```bash
mvn spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

## Endpoints

| Método | Ruta | Descripción |
|--------|------|-------------|
| GET    | `/spendyapi/v1/usuarios`    | Listar usuarios |
| POST   | `/spendyapi/v1/usuarios`    | Crear usuario |
| GET    | `/spendyapi/v1/gastos`      | Listar gastos |
| POST   | `/spendyapi/v1/gastos`      | Crear gasto |
| PUT    | `/spendyapi/v1/gastos/{id}` | Actualizar gasto |
| DELETE | `/spendyapi/v1/gastos/{id}` | Eliminar gasto |
| GET    | `/spendyapi/v1/categorias`  | Listar categorías |
| POST   | `/spendyapi/v1/categorias`  | Crear categoría |
| GET    | `/spendyapi/v1/comercios`   | Listar comercios |
| POST   | `/spendyapi/v1/comercios`   | Crear comercio |
| GET    | `/spendyapi/v1/metodosPago` | Listar métodos de pago |
| POST   | `/spendyapi/v1/metodosPago` | Crear método de pago |

## Consola H2

Disponible en `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:spendy_bd`
- Usuario: `sa`
- Contraseña: *(vacía)*

## Bugs corregidos respecto al original

1. **pom.xml** — versión Spring Boot `4.0.3` no existe → corregida a `3.4.1`
2. **pom.xml** — dependencia `spring-boot-h2console` no existe → reemplazada por `com.h2database:h2`
3. **pom.xml** — dependencia `spring-boot-starter-webmvc` no existe → reemplazada por `spring-boot-starter-web`
4. **CorsConfig.java** — paquete `com.spendy.config` fuera del component scan → movido a `com.example.Spendy.config`
5. **MetodoPagoServicio.java** — archivo completamente vacío → implementado
6. **IMetodoPagoRepositorio** — se llamaba `IMetodoPago.java` → renombrado correctamente
7. **Todos los modelos** — faltaba constructor vacío requerido por JPA/Hibernate → agregado
8. **Categoria.java** — dos campos mapeados a la misma columna `presupuesto_asignado` → separados
9. **Comercio.java** — relación circular `Gasto → Comercio → Gasto` → eliminada
10. **Usuario.java / Gasto.java** — referencias circulares en JSON → `@JsonIgnore` en colecciones
