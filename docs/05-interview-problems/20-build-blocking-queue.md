# 20 - Build Your Own Blocking Queue

## 1️⃣ Concept Explanation (Simple)

A BlockingQueue is a queue where:

- put() waits if the queue is full
- take() waits if the queue is empty

It blocks threads safely using wait/notify.

---

## 2️⃣ Why It Exists (Problem It Solves)

Without blocking:

- Producer may overflow queue
- Consumer may read null
- Busy waiting wastes CPU

BlockingQueue solves:
✔ Backpressure  
✔ Thread coordination  
✔ Safe communication

---

## 3️⃣ Code Example

👉 Implementation:

- [CustomBlockingQueue.java](../../src/main/java/com/yourname/concurrency/interview/CustomBlockingQueue.java)

---

## 4️⃣ What Happens Internally

- Queue has fixed capacity
- put() waits when full
- take() waits when empty
- notifyAll() wakes up waiting threads

Uses intrinsic lock (synchronized).

---

## 5️⃣ Interview Questions

- Why use while instead of if?
- Why notifyAll instead of notify?
- How does ArrayBlockingQueue differ internally?
- What happens during spurious wakeups?

---

## 6️⃣ Common Mistakes

❌ Using if instead of while  
❌ Using notify instead of notifyAll  
❌ Forgetting to synchronize methods  
❌ Not considering spurious wakeups  