# Part 3 – High-Level Concurrency API

In this part, we move from low-level thread management to modern,
high-level concurrency utilities provided by the Java standard library.

These tools are safer, more scalable, and preferred in real-world applications.

---

## 1️⃣ Executor Framework

### 1. Concept Explanation

The Executor Framework abstracts thread creation and management.
Instead of manually creating threads, you submit tasks to a thread pool.

### 2. Why It Exists

- Creating threads manually is expensive
- Managing lifecycle is complex
- Thread pools improve performance and scalability
- Allows task-based programming instead of thread-based programming

### 3. Code Example

- **ExecutorServiceExample.java** – Using a fixed thread pool  
  [Click to view](src/main/java/com/yourname/concurrency/highlevel/executor/ExecutorServiceExample.java)

**What we learn:**
- How to create a thread pool
- How to submit Runnable and Callable tasks
- How to properly shut down the executor

### 4. What Happens Internally

- Executor maintains a thread pool
- Tasks are placed into a blocking queue
- Worker threads pull tasks and execute them
- Reuses threads instead of constantly creating new ones

### 5. Interview Questions

1. Difference between newFixedThreadPool and newCachedThreadPool?
2. Why should you shut down an ExecutorService?
3. What happens if you don’t shut it down?

### 6. Common Mistakes

- Forgetting shutdown()
- Using too many threads
- Blocking inside thread pool tasks

---