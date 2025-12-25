# transaction-service
Microservicio de Transacciones

## Descripcion de arquitectura

Se trata de 3 microservicios creados usando el framework quarkus 3.30 los cuales
siguen un modelo de Base de Datos por Microservicio para garantizar el desacoplamiento.
La comunicación principal para la transferencia es Asíncrona (Event-Driven) mediante Kafka
para asegurar la consistencia de eventos.

### customer-service:
https://github.com/m-serrano/customer-service

Expone la identidad del Customer.

### account-service:
https://github.com/m-serrano/account-service

Acceso a los Accounts que poseen los Customers.

### transaction-service:
https://github.com/m-serrano/transaction-service

Orquestador de transacciones de dinero entre cuentas y emisor de eventos.
Tiene la funciona adicional de permitir generar tokens jwt reqeuridos para invocar algunos endpoints.

## Endpoints disponibles

1. POST http://localhost:8082/security/token

   Obtener un token JWT, requiriendo únicamente suministrar un correo de un customer. 
   Dicho token tendrá el ROLE del customer asociado con el correo. 
   
   Solo con este token se podrán utilizar los endpoints que lo requieren. 

2. GET http://localhost:8082/transactions           [requiere autenticacion con bearer token jwt] Solo para ROLE_USER

   Consultar la lista de todas las transacciones. 

3. POST http://localhost:8082/transactions/transfer [requiere autenticacion con bearer token jwt] Solo para ROLE_USER o ROLE_ADMIN

   Realizar transferencia de dinero entre dos cuentas.
   Tiene 3 métricas de Prometheus:
   ```
   transactions_success_total:  Contador de transacciones exitosas
   transactions_failed_total:   Contador de transacciones fallidas
   transactions_amount_total:   Contador del acumulado de los montos de transacciones

4. GET http://localhost:8082/q/health

   Health check

5. GET http://localhost:8082/q/metrics

    Con este endpoint se pueden observar las 3 metricas del endpoint POST /transactions/transfer.

## Ejemplos de uso

1. Generar token JWT
   ``` BASH
   curl --request POST \
    --url http://localhost:8082/security/token \
    --header 'content-type: application/json' \
    --data '{
    "email": "user2@email.com"
    }'
    ```

2. Consultar la lista de todas las transacciones.
   ``` BASH
   curl --request GET \
   --url http://localhost:8082/transactions \
   --header 'Authorization: Bearer TOKEN_JWT'
   ```
3. Realizar transferencia de dinero.
   ``` BASH
   curl --request POST \
   --url http://localhost:8082/transactions/transfer \
   --header 'Authorization: Bearer TOKEN_JWT' \
   --header 'content-type: application/json' \
   --data '{
   "sourceEmail": "user2@email.com",
   "sourceAccount": "100002000002",
   "targetAccount": "100002000001",
   "amount": 1000,
   "description": "Test1"
   }'
   ```
4. Health Check
   ``` BASH
   curl --request GET \
   --url http://localhost:8082/q/health
   ```
5. Metrics
   ``` BASH
   curl --request GET \
   --url http://localhost:8082/q/metrics
   ```

## Credenciales y datos de prueba

En la base de datos de customer-service (Lista de customers):
```SQL
INSERT INTO CUSTOMER (id, name, document, email, role, status)
VALUES ('1000', 'User1', '1000000', 'user1@email.com', 'ROLE_USER', 'ACTIVE');

INSERT INTO CUSTOMER (id, name, document, email, role, status)
VALUES ('1001', 'User2', '1001000', 'user2@email.com', 'ROLE_USER', 'ACTIVE');

INSERT INTO CUSTOMER (id, name, document, email, role, status)
VALUES ('1002', 'User3', '1002000', 'user3@email.com', 'ROLE_ADMIN', 'ACTIVE');
```

En la base de datos de account-service (Lista de cuentas):
```SQL
INSERT INTO ACCOUNTS(accountNumber, customerId, balance, type, status)
VALUES ('100002000001', '1000', 20000, 'SAVINGS', 'ACTIVE');

INSERT INTO ACCOUNTS(accountNumber, customerId, balance, type, status)
VALUES ('100002000002', '1001', 30000, 'SAVINGS', 'ACTIVE');

INSERT INTO ACCOUNTS(accountNumber, customerId, balance, type, status)
VALUES ('100002000003', '1002', 10000, 'CHECKING', 'ACTIVE' );
```


## Requerimientos

- JDK 17+
- GraalVM
- Colima o Docker

# Instrucciones de ejecución

Para levantar cada proyecto ejecutar este comando:

> ./mvnw quarkus:dev

# NOTA Importante:
Esperar a que levante cada servicio antes de seguir con el siguiente, para que no se
dupliquen las instancias de kafka que estan configuradas en account-service y
transaction-service. Caso contrario las transferencias podrian quedar en estatus PENDING