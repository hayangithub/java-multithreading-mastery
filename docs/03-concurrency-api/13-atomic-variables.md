## 5️⃣ Atomic Variables

### Concept Explanation

Atomic variables provide lock-free, thread-safe operations
on single variables.

Example:
- AtomicInteger
- AtomicLong
- AtomicBoolean
- AtomicReference

They use low-level CPU instructions (CAS – Compare And Swap).

---

### Why It Exists

- synchronized is heavyweight
- volatile doesn’t guarantee atomicity
- Need fast, lock-free thread-safe operations

Atomic classes provide:
- Visibility
- Atomicity
- Better performance under low contention

---

### Code Example

- **AtomicIntegerExample.java**  
  [Click to view](../../src/main/java/com/yourname/concurrency/highlevel/atomic/AtomicIntegerExample.java)

**What we learn:**

- How to use AtomicInteger
- Difference between incrementAndGet() and getAndIncrement()
- Lock-free thread safety

---

### What Happens Internally

- Uses CAS (Compare-And-Swap)
- No blocking
- If value changed by another thread, retry operation
- Very efficient for simple counters

---

### Interview Questions

1. What is CAS?
2. Difference between AtomicInteger and synchronized?
3. When should you use Atomic variables?
4. What is ABA problem?

---

### Common Mistakes

- Using atomic variables for complex multi-step logic
- Assuming they replace all synchronization
- Ignoring contention performance issues