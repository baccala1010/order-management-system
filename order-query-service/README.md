# CQRS Order Management Demo

Простая демонстрация CQRS/ES-инспирированной архитектуры на Kotlin/Spring Boot. Включает четыре сервиса:

- **order-command-service** (порт 8081) — запись заказов, публикация событий в in-memory очередь + REST пересылка.
- **event-handler-service** (порт 8083) — принимает события, обновляет read model через REST.
- **order-query-service** (порт 8082) — денормализованная модель и REST API чтения.
- **api-gateway** (порт 8080) — единая точка доступа (
  `/orders`, `/orders/{id}`, `/orders/{id}/status`).

## Архитектура
```
client -> api-gateway -----> order-command-service ----> PostgreSQL (write)
                      |                     |
                      |                     v
                      |        in-memory events + REST relay
                      |                     |
                      v                     v
                order-query-service <--- event-handler-service
                      |
                      v
              PostgreSQL (read model)
```

## Локальный запуск
1. **PostgreSQL**: нужны две БД `order_command` и `order_query`, пользователь `order_user/order_pass`.
   ```bash
   sudo -u postgres psql -c "CREATE ROLE order_user WITH LOGIN PASSWORD 'order_pass';"
   sudo -u postgres psql -c "CREATE DATABASE order_command OWNER order_user;"
   sudo -u postgres psql -c "CREATE DATABASE order_query OWNER order_user;"
   ```
2. **JDK 17**: выставить `JAVA_HOME` или использовать SDKMAN/alternatives. Пример:
   ```bash
   export JAVA_HOME=/usr/lib/jvm/java-17-openjdk
   export PATH="$JAVA_HOME/bin:$PATH"
   ```
3. **Сборка**: в каждом модуле `./gradlew bootRun` (отдельное окно на сервис). Порядок: query → command → event handler → gateway.
4. **Проверка**:
   ```bash
   curl -X POST http://localhost:8080/orders -H 'Content-Type: application/json' -d '{"customerId":1,"productName":"Book","quantity":2}'
   curl http://localhost:8080/orders
   ```

## Полезные ссылки
- `order-command-service/src/main/kotlin/.../OrderController.kt`
- `event-handler-service/src/main/kotlin/.../OrderEventController.kt`
- `order-query-service/src/main/kotlin/.../OrderQueryController.kt`
- `api-gateway/src/main/kotlin/.../OrderGatewayController.kt`

