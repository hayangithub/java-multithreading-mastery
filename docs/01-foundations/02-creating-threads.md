# Creating Threads in Java

**Concept:**  
Threads can be created in Java using either the `Thread` class or the `Runnable` / `Callable` interfaces.

**Examples:**

- **SimpleThread.java** – Extending `Thread`  
  [Click to view class](../../src/main/java/com/yourname/concurrency/foundations/threadcreation/SimpleThread.java)  
  *What you learn:* How to create a thread by subclassing Thread.

- **RunnableExample.java** – Implementing `Runnable`  
  [Click to view class](../../src/main/java/com/yourname/concurrency/foundations/threadcreation/RunnableExample.java)  
  *What you learn:* Preferred approach to create threads without extending Thread.

- **CallableExample.java** – Implementing `Callable`  
  [Click to view class](../../src/main/java/com/yourname/concurrency/foundations/threadcreation/CallableExample.java)  
  *What you learn:* How to execute threads that return a result.

**Key Points:**
- start() begins execution of a thread
- run() should never be called directly
- Callable allows return values & exceptions