## 3️⃣ volatile Keyword

### Concept
`volatile` ensures that **reads/writes to a variable are visible to all threads**.

### Why It Exists
- Prevents caching issues where one thread may not see updates made by another
- Guarantees visibility but **does not provide atomicity**

### Code Example
- **VolatileExample.java** – Demonstrates visibility guarantee  
  [Click to view](src/main/java/com/yourname/concurrency/synchronization/volatileexample/VolatileExample.java)

**What we learn:**
- How to safely share single variables between threads
- When to use volatile vs synchronized

### What Happens Internally
- JVM ensures that reads/writes go directly to main memory, not CPU cache
- Prevents reordering of volatile variable operations

### Interview Questions
1. What does `volatile` do in Java?
2. Difference between volatile and synchronized?
3. Can volatile guarantee atomicity?

### Common Mistakes
- Assuming volatile makes compound operations (like ++ counter) atomic
- Using volatile when synchronized is required for complex operations
- Confusing volatile with thread-safe collections

---