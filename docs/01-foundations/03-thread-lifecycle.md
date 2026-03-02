# Thread Lifecycle

## 1️⃣ Concept Explanation

In Java, a thread goes through several **states** from creation to termination.  
The main thread states are:

- **NEW:** Thread object created but not started
- **RUNNABLE:** Ready to run, waiting for CPU
- **RUNNING:** Thread is executing on CPU
- **BLOCKED:** Waiting to enter synchronized block/method
- **WAITING:** Waiting indefinitely for another thread to notify
- **TIMED_WAITING:** Waiting for a limited amount of time (`sleep()`, `join(timeout)`)
- **TERMINATED:** Thread has completed execution

Understanding these states is crucial for writing correct concurrent programs.

---

## 2️⃣ Why It Exists

Thread lifecycle management exists to:

- **Coordinate execution order** of multiple threads
- **Prevent race conditions** by understanding when threads are waiting or blocked
- **Improve performance** by avoiding unnecessary CPU usage
- **Debug concurrency issues** more effectively

Without proper knowledge of thread states, threads may be misused, leading to deadlocks, missed signals, or unpredictable behavior.

---

## 3️⃣ Code Examples

### 3.1 ThreadStateDemo.java – Observing Thread States

[View Example → ThreadStateDemo.java](src/main/java/com/yourname/concurrency/foundations/lifecycle/ThreadStateDemo.java)

**Explanation:** Shows NEW, RUNNABLE, TIMED_WAITING, and TERMINATED states.

**What we learn:** How to query thread states and observe lifecycle transitions.

---

### 3.2 ThreadJoinDemo.java – Coordinating Threads

[View Example → ThreadJoinDemo.java](src/main/java/com/yourname/concurrency/foundations/lifecycle/ThreadJoinDemo.java)

**Explanation:** Demonstrates using `join()` so one thread waits for another.

**What we learn:** Control execution order, synchronize completion of tasks.

---

### 3.3 ThreadYieldDemo.java – Suggesting Thread Scheduler

[View Example → ThreadYieldDemo.java](src/main/java/com/yourname/concurrency/foundations/lifecycle/ThreadYieldDemo.java)

**Explanation:** Shows how `yield()` allows a thread to give up CPU voluntarily.

**What we learn:** How thread scheduling hints work; understand cooperative multitasking.

---

## 4️⃣ What Happens Internally

- **Thread Creation:** Thread object is in **NEW** state
- **start():** Moves thread to **RUNNABLE**, ready to be scheduled by OS
- **CPU Scheduling:** OS decides which RUNNABLE thread gets CPU → becomes RUNNING
- **Blocked / Waiting / Timed Waiting:** Thread waits for lock, signal, or timeout
- **Termination:** Thread finishes execution → **TERMINATED**, resources are released

> JVM and OS handle most scheduling, but understanding states helps avoid concurrency issues like deadlocks and starvation.

---

## 5️⃣ Interview Questions

1. Name all thread states in Java and explain transitions.
2. What is the difference between `BLOCKED` and `WAITING`?
3. How does `join()` work and when would you use it?
4. What does `yield()` do? Is it guaranteed to pause the thread?
5. How can thread state knowledge help prevent deadlocks?

---

## 6️⃣ Common Mistakes

- Ignoring thread states when debugging concurrency issues
- Overusing `sleep()` to control thread order instead of proper coordination
- Assuming `yield()` guarantees another thread will run
- Not using `join()` when threads must finish before proceeding
- Forgetting that a terminated thread cannot be restarted

---

**Next Chapter Preview:**  
We will explore **Race Conditions**, the classic problem of threads sharing resources, and how to avoid them using synchronization mechanisms.