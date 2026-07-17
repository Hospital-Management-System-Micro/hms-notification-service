# hms-notification-service

Event-driven Notification Handler.

## Entity Relationship Diagram (Local Domain)

```mermaid
erDiagram
    NOTIFICATION_ALERT ||--o{ DELIVERY_LOG : logs
```

## Setup Instructions
1. Navigate to this directory.
2. Run `mvn clean install`.
3. Start via `mvn spring-boot:run` or docker-compose.
