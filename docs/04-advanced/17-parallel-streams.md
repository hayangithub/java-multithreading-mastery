# Parallel Streams

## 1️⃣ Concept Explanation

Parallel Streams allow operations on collections to run in parallel
using the ForkJoinPool.

Example:
list.parallelStream()

---

## 2️⃣ Why It Exists

- Easy parallelization of collection operations
- No manual thread management
- Functional programming style

---

## 3️⃣ Code Example

- **ParallelStreamExample.java**  
  [Click to view](../../src/main/java/com/yourname/concurrency/advanced/parallelstream/ParallelStreamExample.java)

**What we learn:**
- parallelStream()
- Performance trade-offs
- When parallelism helps

---

## 4️⃣ What Happens Internally

- Uses ForkJoinPool.commonPool()
- Splits collection into chunks
- Processes chunks in parallel
- Combines results

---

## 5️⃣ Interview Questions

1. When should you use parallel streams?
2. What are their limitations?
3. How to control thread pool for parallel streams?

---

## 6️⃣ Common Mistakes

- Using for small datasets
- Performing blocking operations
- Mutating shared state inside stream