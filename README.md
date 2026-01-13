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