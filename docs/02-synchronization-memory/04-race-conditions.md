## 1️⃣ Race Conditions

### Concept
A race condition occurs when **two or more threads access shared data concurrently**, and the final outcome depends on the order of execution.

### Why It Exists
- Multiple threads modifying the same variable at the same time can lead to inconsistent or incorrect results.
- Understanding race conditions is essential to write **thread-safe code**.

### Code Example
- **UnsafeCounter.java** – Demonstrates race conditions  
  [Click to view](src/main/java/com/yourname/concurrency/synchronization/racecondition/UnsafeCounter.java)

**What we learn:**
- How shared variables can be corrupted by concurrent access
- Why synchronization is needed

### What Happens Internally
- Multiple threads read and write memory locations without any guarantees of ordering
- CPU may execute instructions in a different order due to caching and reordering

### Interview Questions
1. What is a race condition?
2. Give an example of a race condition in Java.
3. How can you prevent race conditions?

### Common Mistakes
- Ignoring thread safety when multiple threads share a variable
- Using naive counters without synchronization
- Confusing race conditions with deadlocks

---