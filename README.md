
# Week 7 – Kafka Events Project (Spring Boot + Kafka 3.5.0)

Kafka version assumed: kafka_2.13-3.5.0  
Kafka port: 9092

## 1. Kafka Setup (Step by Step)

### 1.1 Download Kafka 3.5.0 (Scala 2.13)

Download `kafka_2.13-3.5.0` from the Apache Kafka website and extract it, e.g.:

- Windows: `C:\kafka\kafka_2.13-3.5.0`
- Linux/Mac: `/opt/kafka_2.13-3.5.0`

### 1.2 Start Zookeeper

**Windows (Command Prompt):**

```bat
cd C:\kafka\kafka_2.13-3.5.0
bin\windows\zookeeper-server-start.bat config\zookeeper.properties
```

**Linux/Mac:**

```bash
cd /opt/kafka_2.13-3.5.0
bin/zookeeper-server-start.sh config/zookeeper.properties
```

Keep this terminal open.

### 1.3 Start Kafka Broker (port 9092)

Open a **new** terminal.

**Windows:**

```bat
cd C:\kafka\kafka_2.13-3.5.0
bin\windows\kafka-server-start.bat config\server.properties
```

**Linux/Mac:**

```bash
cd /opt/kafka_2.13-3.5.0
bin/kafka-server-start.sh config/server.properties
```

### 1.4 Create the topic `orders-topic` with 3 partitions

Open another terminal.

**Windows:**

```bat
cd C:\kafka\kafka_2.13-3.5.0
bin\windows\kafka-topics.bat --create --topic orders-topic --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1
```

**Linux/Mac:**

```bash
cd /opt/kafka_2.13-3.5.0
bin/kafka-topics.sh --create --topic orders-topic --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1
```

Check topic details:

```bat
bin\windows\kafka-topics.bat --describe --topic orders-topic --bootstrap-server localhost:9092
```

You should see 3 partitions.****

## 2. Run the Spring Boot Project
 
 Run the main class: `Week7KafkaApplication`.

The app runs on: `http://localhost:8080`.

## 3. Kafka Fundamentals in This Project

- **Topic:** `orders-topic` – logical stream of `OrderEvent` messages.
- **Partitions:** 3 – messages are distributed across 3 partitions.
- **Offsets:** each message in a partition gets a sequential offset (0,1,2...).

The consumer logs **topic, partition, offset** on every message so you can see how Kafka stores them.

## 4. REST → Kafka → Consumer (Postman Commands)

### 4.1 Publish Order Event

****Method:** POST**  
**URL:** `http://localhost:8080/orders/publish`

**Body (JSON):**

```json
{
  "orderId": "ORD-1001",
  "userId": "USER-1",
  "product": "Laptop",
  "amount": 85000,
  "status": "CREATED"
}
```

or let backend set status:

```json
{
  "orderId": "ORD-1002",
  "userId": "USER-2",
  "product": "Phone",
  "amount": 25000
}
```

**Response:**

```text
Order event published for orderId=ORD-1001
```

### 4.2 Observe Consumer Output

In the Spring Boot console you should see:

```text
---- Kafka Consumer Received ----
Topic: orders-topic
Partition: 1
Offset: 0
OrderId: ORD-1001
UserId: USER-1
Product: Laptop
Amount: 85000.0
Status: CREATED
---------------------------------
```

That is your **Kafka consumer** reading messages from `orders-topic`.

## 5. Optional: Kafka CLI Consumer

You can also see messages using Kafka CLI.

**Windows:**

```bat
cd C:\kafka\kafka_2.13-3.5.0
bin\windows\kafka-console-consumer.bat --topic orders-topic --bootstrap-server localhost:9092 --from-beginning
```

**Linux/Mac:**

```bash
cd /opt/kafka_2.13-3.5.0
bin/kafka-console-consumer.sh --topic orders-topic --bootstrap-server localhost:9092 --from-beginning
```


