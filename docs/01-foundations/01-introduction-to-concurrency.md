# Introduction to Concurrency

## 1. Concept

**Concurrency** in programming is the ability of a system to run multiple tasks seemingly at the same time. In Java, this is primarily achieved using **threads**, which are lightweight units of execution within a process.

Concurrency allows programs to:

- Improve responsiveness
- Utilize CPU efficiently
- Perform multiple tasks simultaneously (I/O + computation)
- Build scalable, high-performance systems

> Note: Concurrency is about dealing with **lots of things at once**, while **parallelism** is about doing **many things at the same exact time** (multiple cores).

**Analogy / Real-life example for Concurrency:**
  Imagine a single chef in a kitchen. The chef can:

- Start boiling water for pasta

- While waiting for the water to boil, chop vegetables

- Stir a sauce on the stove

- Finally, combine everything

> The chef is switching between tasks, giving the illusion that they are being done at the same time. The chef can only work on one task physically at a time, but all tasks progress concurrently.

>Key point: Concurrency is about structure, not speed. Multiple tasks can be in progress, but not necessarily executed at the same exact instant.


**Analogy / Real-life example for Parallelism:**
  Imagine four chefs in the same kitchen:

- Chef 1 boils pasta

- Chef 2 chops vegetables

- Chef 3 prepares the sauce

- Chef 4 bakes the bread

> Now, all tasks happen simultaneously because there are multiple people (processors) working at once.

> Key point: Parallelism requires hardware capable of simultaneous execution. Concurrency can exist without parallelism.


Definition: A way to achieve concurrency (and sometimes parallelism) by having multiple threads within a single program. Threads share the same memory space.

**Analogy / Real-life example for Multithreading:**
 Think of a single chef with multiple helpers (threads) in the same kitchen:

- Chef handles cooking
- Helper 1 washes vegetables
- Helper 2 preheats oven
- Helper 3 prepares ingredients

All threads share the same kitchen (memory / resources) and can work concurrently. On a multi-core CPU, threads may even run in parallel.

> Key point: Multithreading is an implementation tool to achieve concurrency and sometimes parallelism.

| Term           | What it means                      | Real-life example                       |
| -------------- | ---------------------------------- | --------------------------------------- |
| Concurrency    | Managing multiple tasks            | One chef switching between tasks        |
| Parallelism    | Doing tasks literally at same time | Multiple chefs working simultaneously   |
| Multithreading | Multiple threads in one program    | Chef + helpers sharing the same kitchen |


---

## 2. Why Concurrency Exists

Consider a simple scenario:

- You are building a server that handles thousands of client requests.
- Without concurrency, the server can only process one request at a time → long wait times.
- With concurrency, multiple requests can be handled by separate threads → faster response and better CPU utilization.

Concurrency also helps in:

- Background tasks (e.g., logging, notifications)
- Asynchronous I/O (e.g., reading files, network calls)
- Real-time systems

---

## 3. Code Example: Creating a Simple Thread

```java
// Runnable implementation
class MyTask implements Runnable {
    private String name;

    public MyTask(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println(name + " is running on thread: " + Thread.currentThread().getName());
    }
}

public class ConcurrencyDemo {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyTask("Task 1"));
        Thread t2 = new Thread(new MyTask("Task 2"));

        t1.start();
        t2.start();
    }
}
```

---
### Key Examples

1. **SimpleThread.java** – Extending `Thread`  
   [View Example → SimpleThread.java](src/main/java/com/yourname/concurrency/foundations/threadcreation/SimpleThread.java)  
   **Explanation:** Demonstrates creating a thread by extending the `Thread` class.  
   **What we learn:** How to create a thread, start it, and see it execute independently.

2. **RunnableExample.java** – Implementing `Runnable`  
   [View Example → RunnableExample.java](src/main/java/com/yourname/concurrency/foundations/threadcreation/RunnableExample.java)  
   **Explanation:** Shows creating a thread using the `Runnable` interface instead of extending `Thread`.  
   **What we learn:** The preferred way to define thread tasks and improve code flexibility.

3. **CallableExample.java** – Using `Callable` and `FutureTask`  
   [View Example → CallableExample.java](src/main/java/com/yourname/concurrency/foundations/threadcreation/CallableExample.java)  
   **Explanation:** Demonstrates creating a thread that returns a result using `Callable` and `FutureTask`.  
   **What we learn:** How to execute tasks that return a value or throw exceptions.

4. **ThreadNamingDemo.java** – Naming threads  
   [View Example → ThreadNamingDemo.java](src/main/java/com/yourname/concurrency/foundations/threadcreation/ThreadNamingDemo.java)  
   **Explanation:** Shows how to set meaningful thread names.  
   **What we learn:** Makes debugging and logging easier by identifying threads clearly.

5. **ThreadSleepDemo.java** – Using `Thread.sleep()`  
   [View Example → ThreadSleepDemo.java](src/main/java/com/yourname/concurrency/foundations/threadcreation/ThreadSleepDemo.java)  
   **Explanation:** Pauses thread execution for a specific duration.  
   **What we learn:** How threads can be delayed without blocking other threads, simulating real-world waiting tasks.

---
## 4. Internal Mechanics
- Thread Scheduling: The JVM delegates thread scheduling to the OS. Exact execution order is not guaranteed.

- Context Switching: The CPU switches between threads quickly to give the illusion of simultaneous execution.

- Lightweight: Threads share memory (heap) but have their own stack and program counter.

- Thread Safety Consideration: When multiple threads share data, race conditions may occur. This is handled later via synchronized, locks, or concurrent collections.

## 5. Interview Questions

- What is the difference between concurrency and parallelism?

- How does Java achieve concurrency?

- What is a thread in Java, and how does it differ from a process?

- Explain how context switching works.

- What problems can arise when multiple threads access shared resources?

## 6. Common Mistakes

- Assuming threads always execute in the order they are started

- Ignoring thread-safety when accessing shared variables

- Overusing threads (can lead to performance degradation due to context switching)

- Confusing concurrency with parallelism