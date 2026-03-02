# ThreadLocal

## 1️⃣ Concept Explanation

ThreadLocal provides thread-specific variables.

Each thread accessing the variable gets its own independent copy.

---

## 2️⃣ Why It Exists

- Avoids shared mutable state
- Useful for per-thread context (e.g., user session, transaction ID)
- Eliminates synchronization needs for certain scenarios

---

## 3️⃣ Code Example

- **ThreadLocalExample.java**  
  [Click to view](../../src/main/java/com/yourname/concurrency/advanced/threadlocal/ThreadLocalExample.java)

**What we learn:**
- Setting and getting thread-specific values
- Avoiding shared data issues

---

## 4️⃣ What Happens Internally

- Each Thread object contains a ThreadLocalMap
- Values are stored per-thread
- No locking required

---

## 5️⃣ Interview Questions

1. What is ThreadLocal used for?
2. Can ThreadLocal cause memory leaks?
3. How does ThreadLocalMap work?

---

## 6️⃣ Common Mistakes

- Forgetting remove() in thread pools
- Using ThreadLocal as global storage
- Ignoring memory leak risks