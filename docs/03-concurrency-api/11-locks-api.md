## 4️⃣ Locks (ReentrantLock)

### 1. Concept Explanation

ReentrantLock is an advanced alternative to synchronized.
It provides more flexible locking mechanisms.

### 2. Why It Exists

- Try locking without blocking
- Interruptible lock acquisition
- Fairness policies

### 3. Code Example

- **ReentrantLockExample.java** – Using explicit locks  
  [Click to view](src/main/java/com/yourname/concurrency/highlevel/locks/ReentrantLockExample.java)

**What we learn:**
- lock()
- unlock()
- tryLock()

### 4. What Happens Internally

- Uses explicit Lock interface
- Provides more control than synchronized
- Must manually release locks

### 5. Interview Questions

1. Difference between synchronized and ReentrantLock?
2. What is a fair lock?
3. What happens if unlock() is not called?

### 6. Common Mistakes

- Forgetting unlock() in finally block
- Using lock when synchronized is sufficient
- Causing deadlocks with multiple locks

---