┌─────────────────────────────────────────────────────────────┐
│ EVENT SERVICE │
│ ┌──────────────┐ │
│ │ REST API │ ← Other services call this via HTTP │
│ └──────┬───────┘ │
│ │ │
│ ▼ │
│ ┌──────────────────────────────────────────┐ │
│ │ RabbitMQ Integration (ONLY HERE!)       │ │
│ │ • RabbitTemplate │ │
│ │ • Exchange/Queue/Binding Configuration │ │
│ │ • Message Publishing Logic │ │
│ └──────────────────┬───────────────────────┘ │
└─────────────────────┼───────────────────────────────────────┘
│
▼
┌──────────────────┐
│ RabbitMQ Broker │ ← Separate container/server
│ (Docker)        │
└─────────┬─────────┘
│
┌─────────────┼─────────────┐
▼ ▼ ▼
┌──────────┐ ┌──────────┐ ┌──────────┐
│Notification│ │Other │ │ Other │
│ Service │ │ Service │ │ Service │
│ │ │ │ │ │
│ RabbitMQ │ │ RabbitMQ │ │ RabbitMQ │
│ Consumer │ │ Consumer │ │ Consumer │
└──────────┘ └──────────┘ └──────────┘

# Start everything

docker compose up -d

3 images we should have :

    postgres 

    event-service

    rabbit-mq    

# Stop containers

docker compose stop

# Stop and remove containers

docker compose down

# Rebuild and start

docker compose up -d --build

# Display container status

docker compose ps

# Follow logs

docker compose logs -f

for creating shared container RAbbitmq
It creates a Docker network, which allows containers from different Docker Compose projects to communicate.

```bash
docker network create microservices-network
```

Test event flow with :

docker exec event-rabbitmq rabbitmqadmin publish \
exchange=product.exchange \
routing_key=product.created \
payload='{"id":"550e8400-e29b-41d4-a716-446655440001","status":"PENDING","createdAt":"2026-12-22T20:00:00Z","type":
"PRODUCT_CREATED"}'

echo '-Dawt.toolkit.name=XToolkit' > ~/idea-x11.vmoptions && IDEA_VM_OPTIONS="$HOME/idea-x11.vmoptions" snap run
intellij-idea-community



For the swagger OpenAPI page

```bash
http://localhost:8085/swagger-ui/index.html
```