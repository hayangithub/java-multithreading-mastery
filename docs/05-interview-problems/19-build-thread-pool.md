# 19 - Build Your Own Thread Pool

## 1️⃣ Concept Explanation (Simple)

A Thread Pool is a fixed number of worker threads that:
- Wait for tasks
- Execute tasks
- Reuse threads instead of creating new ones

Instead of creating a new thread for every task, we reuse existing ones.

---

## 2️⃣ Why It Exists (Problem It Solves)

Creating threads is expensive:
- Memory allocation
- OS scheduling cost
- Context switching overhead

Without a thread pool:
- Too many threads → performance degradation
- Possible OutOfMemoryError

Thread Pool solves:
✔ Resource control  
✔ Performance optimization  
✔ Thread reuse

---

## 3️⃣ Code Example

👉 Implementation:

- [SimpleThreadPool.java](../../src/main/java/com/yourname/concurrency/interview/SimpleThreadPool.java)
- [ThreadPoolTest.java](../../src/main/java/com/yourname/concurrency/interview/ThreadPoolTest.java)

---

## 4️⃣ What Happens Internally

- Workers are created at startup
- Tasks are placed into a shared queue
- Workers wait if queue is empty
- notify() wakes up waiting workers
- Threads are reused

This mimics how ExecutorService works internally.

---

## 5️⃣ Interview Questions

- How is this different from ExecutorService?
- What happens if a task throws an exception?
- How would you implement shutdown()?
- How would you implement a bounded queue?
- How would you handle thread starvation?

---

## 6️⃣ Common Mistakes

❌ Not using while loop when waiting  
❌ Not handling InterruptedException properly  
❌ No shutdown mechanism  
❌ Unbounded task queue  