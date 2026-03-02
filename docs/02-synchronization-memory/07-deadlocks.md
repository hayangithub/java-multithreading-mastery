## 4️⃣ Deadlocks

### Concept
A deadlock occurs when **two or more threads are waiting indefinitely for each other to release resources**.

### Why It Exists
- Happens when multiple locks are acquired in different orders
- Threads end up waiting forever → program stalls

### Code Example
- **DeadlockDemo.java** – Demonstrates a simple deadlock scenario  
  [Click to view](src/main/java/com/yourname/concurrency/synchronization/deadlock/DeadlockDemo.java)

**What we learn:**
- How deadlocks happen
- Importance of lock ordering and careful synchronization

### What Happens Internally
- Each thread holds one lock and waits for another
- JVM cannot break the cycle automatically
- Threads remain blocked indefinitely until killed

### Interview Questions
1. What is a deadlock?
2. How can you prevent or resolve deadlocks in Java?
3. Explain resource ordering and tryLock approach.

### Common Mistakes
- Acquiring multiple locks without consistent ordering
- Ignoring the possibility of deadlocks in concurrent design
- Using synchronized blocks carelessly in nested locks
