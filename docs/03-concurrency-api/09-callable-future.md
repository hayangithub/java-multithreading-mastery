## 2️⃣ ️Callable & Future

### Concept Explanation

`Callable` is similar to `Runnable`, but it:

- Returns a result
- Can throw checked exceptions

`Future` represents the result of an asynchronous computation.

Together, they allow threads to compute values and return them safely.

---

### Why It Exists

- Runnable cannot return values
- We need a way to retrieve results from background tasks
- Enables asynchronous computation with result handling

---

### Code Example

- **CallableFutureExample.java**  
  [Click to view](../../src/main/java/com/yourname/concurrency/highlevel/callable/CallableFutureExample.java)

**What we learn:**

- How to submit a Callable to ExecutorService
- How to retrieve results using Future
- How blocking works with get()

---

### What Happens Internally

- Executor submits Callable task
- Worker thread executes it
- Result stored inside Future
- Calling `future.get()` blocks until result is available

---

### Interview Questions

1. Difference between Runnable and Callable?
2. What is Future?
3. What happens if you call get() before task completes?
4. How do you cancel a Future?

---

### Common Mistakes

- Calling `get()` immediately (turns async into blocking)
- Forgetting to handle exceptions
- Not shutting down ExecutorService