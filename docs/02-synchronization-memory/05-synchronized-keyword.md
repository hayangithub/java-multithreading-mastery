## 2️⃣ synchronized Keyword

### Concept
The `synchronized` keyword **ensures only one thread can access a critical section at a time**.

### Why It Exists
- Prevents race conditions by providing **mutual exclusion**
- Ensures visibility of changes to other threads

### Code Example
- **SynchronizedExample.java** – Using synchronized methods/blocks  
  [Click to view](src/main/java/com/yourname/concurrency/synchronization/synchronizeddemo/SynchronizedExample.java)

**What we learn:**
- How to protect shared resources
- Difference between synchronized methods and synchronized blocks

### What Happens Internally
- JVM acquires a monitor lock on the object before entering the synchronized block/method
- Other threads trying to enter are blocked until the lock is released

### Interview Questions
1. What does `synchronized` do in Java?
2. Difference between synchronized method and synchronized block?
3. Can synchronized be static? Why?

### Common Mistakes
- Synchronizing too large a block → performance bottleneck
- Forgetting to synchronize when accessing shared mutable data
- Using multiple locks incorrectly → potential deadlocks

---