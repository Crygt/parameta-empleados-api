
# Prueba Técnica - Parameta

## Descripción
API REST desarrollada en Java con Spring Boot para la gestión de empleados.

El servicio permite registrar empleados validando sus datos y calculando información adicional como edad actual y tiempo de vinculación.

---

## Tecnologías
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL (Docker)
- Lombok

---

## Ejecución

1. Clonar repositorio:

git clone https://github.com/Crygt/parameta-empleados-api.git


2. Levantar base de datos:

docker run --name mysql-parameta -e MYSQL_ROOT_PASSWORD=123456 -e MYSQL_DATABASE=parameta_db -p 3307:3306 -d mysql:8.0


3. Ejecutar aplicación:

./mvnw spring-boot:run


---

## Endpoint

### POST /api/empleados

Ejm:

```json
{
  "nombres": "Yarmes",
  "apellidos": "Vallejos Ramos",
  "tipoDocumento": "DNI",
  "numeroDocumento": "12345678",
  "fechaNacimiento": "2000-01-15",
  "fechaVinculacion": "2022-03-10",
  "cargo": "Desarrollador",
  "salario": 3500.00
}
 #Funcionalidades
Validación de campos obligatorios
Validación de formato de fechas
Validación de mayoría de edad
Persistencia en MySQL
Cálculo de edad actual
Cálculo de tiempo de vinculación

 #Arquitectura por capas 
Controller
Service
Repository
DTO
Entity

---
