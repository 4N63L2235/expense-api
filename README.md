# ExpenseAPI

API REST para administrar ingresos y gastos personales, consultar transacciones y generar resúmenes financieros por periodo.

Proyecto desarrollado como parte de mi portafolio profesional Backend Java.

## Tecnologías utilizadas

- Java 21
- Spring Boot 3.5.7
- Spring Web
- Spring Data JPA
- Bean Validation
- MySQL
- Swagger / OpenAPI
- Maven

## Funcionalidades

- Registrar ingresos y gastos.
- Consultar todas las transacciones.
- Buscar transacciones por ID.
- Actualizar transacciones.
- Eliminar transacciones.
- Consultar resúmenes financieros por periodo.
- Calcular totales de ingresos, gastos y balance.

## Requisitos

- Java JDK 21.
- MySQL 8 o superior.
- Maven.

## Configuración e instalación

1. Clonar el repositorio:

   ```bash
   git clone https://github.com/4N63L2235/expense-api.git
   ```

2. Entrar al directorio:

   ```bash
   cd expense-api
   ```

3. Configurar las variables de entorno:

   - `DB_URL`: dirección de conexión a MySQL.
   - `DB_USERNAME`: usuario de MySQL.
   - `DB_PASSWORD`: contraseña de MySQL.

   La configuración predeterminada utiliza la base de datos `expenseapi_db`.

4. Ejecutar el proyecto:

   ```bash
   mvn spring-boot:run
   ```

5. Abrir Swagger:

   http://localhost:8080/swagger-ui/index.html

## Endpoints principales

| Método | Endpoint | Descripción |
|---|---|---|
| POST | `/api/transactions` | Registrar transacción |
| GET | `/api/transactions` | Consultar transacciones |
| GET | `/api/transactions/{id}` | Buscar por ID |
| PUT | `/api/transactions/{id}` | Actualizar transacción |
| DELETE | `/api/transactions/{id}` | Eliminar transacción |
| GET | `/api/transactions/summary` | Consultar resumen financiero |

### Ejemplo de registro

```json
{
  "type": "EXPENSE",
  "category": "Comida",
  "description": "Compra de alimentos",
  "amount": 150.00,
  "transactionDate": "2026-12-22"
}
```

## Base de datos

MySQL almacena las transacciones. La persistencia se gestiona mediante Spring Data JPA e Hibernate.

## Autor

Desarrollado por **Ángel Adolfo Mis Cahuich**.

Proyecto de práctica profesional orientado al desarrollo Backend con Java y Spring Boot.