# JVM Memory Model (JMM)

## 1️⃣ Concept Explanation

The Java Memory Model defines how threads interact through memory.

It specifies:
- Visibility
- Ordering
- Atomicity

---

## 2️⃣ Why It Exists

- Modern CPUs reorder instructions
- Threads may cache values
- Without rules, multithreading would be unpredictable

JMM ensures consistent behavior across platforms.

---

## 3️⃣ Code Example

- **MemoryVisibilityExample.java**  
  [Click to view](../../src/main/java/com/yourname/concurrency/advanced/jmm/MemoryVisibilityExample.java)

**What we learn:**
- Visibility problems
- How volatile and synchronized enforce happens-before relationships

---

## 4️⃣ What Happens Internally

- JVM may reorder instructions
- CPU caching affects visibility
- volatile creates memory barriers
- synchronized creates happens-before guarantees

---

## 5️⃣ Interview Questions

1. What is happens-before?
2. What problems does JMM solve?
3. How does volatile interact with JMM?
4. What is instruction reordering?

---

## 6️⃣ Common Mistakes

- Ignoring memory visibility
- Assuming single-core behavior
- Misunderstanding volatile guarantees