# ForkJoinPool

## 1️⃣ Concept Explanation

ForkJoinPool is a specialized thread pool designed for
divide-and-conquer algorithms.

It uses work-stealing to maximize CPU utilization.

---

## 2️⃣ Why It Exists

- Efficient parallelism for recursive tasks
- Better CPU usage
- Improves performance for computational workloads

---

## 3️⃣ Code Example

- **ForkJoinExample.java**  
  [Click to view](../../src/main/java/com/yourname/concurrency/advanced/forkjoin/ForkJoinExample.java)

**What we learn:**
- RecursiveTask usage
- fork() and join()
- Parallel computation

---

## 4️⃣ What Happens Internally

- Tasks split into subtasks (fork)
- Worker threads steal tasks from others
- Results combined using join()

---

## 5️⃣ Interview Questions

1. What is work-stealing?
2. When should you use ForkJoinPool?
3. Difference between ForkJoinPool and ExecutorService?

---

## 6️⃣ Common Mistakes

- Using it for blocking I/O tasks
- Creating too many small tasks
- Ignoring parallelism overhead