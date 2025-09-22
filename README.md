# presta-poc (PoC mínimo)

Proyecto multi-módulo con 3 servicios:
- gateway (puerto 8080)
- catalog-service (puerto 8081)
- order-service (puerto 8082)

## Requisitos
- Java 17 (JDK)
- Maven 3.8+

## Ejecutar local (modo desarrollo)
Desde la raíz del repo, en tres terminales diferentes:
- mvn -pl catalog-service spring-boot:run
- mvn -pl order-service spring-boot:run
- mvn -pl gateway spring-boot:run

Pruebas rápidas:
- Crear producto: POST http://localhost:8081/products  (body JSON: {"nombre":"Camiseta","precio":199.0})
- Crear order: POST http://localhost:8082/orders  (body JSON: {"userId":"00000000-0000-0000-0000-000000000000"})
- Proxy catálogo (gateway): GET http://localhost:8080/catalog/products