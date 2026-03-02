# Producer-Consumer Pattern

## 1️⃣ Concept Explanation

The Producer-Consumer pattern is a concurrency design pattern where:

- Producer threads generate data
- Consumer threads process data
- A shared buffer coordinates communication between them

The buffer prevents producers from overwhelming consumers and vice versa.

---

## 2️⃣ Why It Exists

- Decouples task generation from task processing
- Improves system throughput
- Prevents resource exhaustion
- Enables safe communication between threads

---

## 3️⃣ Code Example

- **ProducerConsumerExample.java**  
  [Click to view](../../src/main/java/com/yourname/concurrency/advanced/producerconsumer/BlockingQueueProducerConsumer.java)

**What we learn:**
- Using BlockingQueue
- Safe inter-thread communication
- Natural backpressure handling

---

## 4️⃣ What Happens Internally

- BlockingQueue handles synchronization internally
- put() blocks if queue is full
- take() blocks if queue is empty
- Eliminates need for manual wait/notify

---

## 5️⃣ Interview Questions

1. What problem does Producer-Consumer solve?
2. Difference between wait/notify and BlockingQueue?
3. What is backpressure?

---

## 6️⃣ Common Mistakes

- Implementing with manual synchronization unnecessarily
- Forgetting to handle interruption
- Using unbounded queues without limits