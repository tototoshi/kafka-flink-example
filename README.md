# Kafka Flink Example

Local development environment for Kafka and Apache Flink using Docker Compose.

## Getting Started

### Start Services

```bash
docker compose up -d
```

### Stop Services

```bash
docker compose down
```

## Accessing Services

- **Kafka**: `localhost:9092`
- **Zookeeper**: `localhost:2181`
- **Flink Web UI**: http://localhost:8081

## Using Kafka

### Create a Topic

```bash
docker exec -it kafka kafka-topics --create --topic my-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
```

### List Topics

```bash
docker exec -it kafka kafka-topics --list --bootstrap-server localhost:9092
```

### Produce Messages

```bash
docker exec -it kafka kafka-console-producer --topic my-topic --bootstrap-server localhost:9092
```

### Consume Messages

```bash
docker exec -it kafka kafka-console-consumer --topic my-topic --bootstrap-server localhost:9092 --from-beginning
```

## Using Flink

Access the Flink Web UI at http://localhost:8081 to:
- Submit jobs
- Monitor running jobs
- View job metrics and logs
