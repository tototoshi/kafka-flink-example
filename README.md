# Kafka Flink Example

A Hello World example demonstrating integration between Spring Boot, Apache Kafka, and Apache Flink.

## Architecture

1. **Spring Boot CLI App**: Sends 10 "Hello World" messages to Kafka topic
2. **Kafka**: Message broker storing the messages
3. **Flink Streaming Job**: Consumes messages from Kafka, processes them (converts to uppercase), and prints results

## Getting Started

### Prerequisites

- Docker and Docker Compose
- Java 17+ (Java 25 recommended with Gradle 9.3+)
- Gradle 9.3+ (or use included wrapper)

### Setup Java Environment

```bash
export JAVA_HOME=/Users/toshi/opt/amazon-corretto-25.jdk/Contents/Home
export PATH=$JAVA_HOME/bin:$PATH
```

### 1. Start Kafka and Flink Services

```bash
docker compose up -d
```

### 2. Create Kafka Topic

```bash
docker exec -it kafka kafka-topics --create --topic hello-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1
```

### 3. Build the Project

```bash
./gradlew clean build
```

### 4. Run Spring Boot Producer

This will send 10 messages to Kafka:

```bash
java -jar build/libs/kafka-flink-example-1.0.0.jar
```

### 5. View Messages from Kafka

```bash
docker exec -it kafka kafka-console-consumer --topic hello-topic --bootstrap-server localhost:9092 --from-beginning
```

You should see output like:
```
Hello World #1
Hello World #2
...
Hello World #10
```

## Accessing Services

- **Kafka**: `localhost:9092`
- **Zookeeper**: `localhost:2181`
- **Flink Web UI**: http://localhost:8081

## Cleanup

```bash
docker compose down
```
