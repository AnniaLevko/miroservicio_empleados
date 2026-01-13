# API manejo de empleados

Este proyecto consiste en la creacion de apis para manejo de empleados

## Pre-requisitos

Docker

## Levantar el proyecto

Para levantar el proyecto:

Desde la raiz del proyecto:
``` docker compose -f docker/docker-compose.yml up --build -d ```

Este comando levanta nuestra app de spring-boot y la base de datos postgres con un volumen para conservar los datos.

## Documentacion APIs

Para ver la documentacion de las APIs:

http://localhost:8080/swagger-ui/index.html



## Ejemplo de APIs

Lista todos los empleados

/employees
![alt text](imagenes/get_employees.png)

Obtiene el empleado dado el id

/employees/{id}
![alt text](imagenes/get_employees_id.png)

Obtiene los empleados que tengan asignado el puesto dado

/employees/search?puesto={puesto}
![alt text](imagenes/get_employees_puesto.png)

Crea un empleado

/employees
![alt text](imagenes/post_employees.png)