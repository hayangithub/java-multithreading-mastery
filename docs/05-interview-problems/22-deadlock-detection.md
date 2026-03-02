# 22 - Deadlock Detection

## 1️⃣ Concept Explanation (Simple)

Deadlock occurs when:

Two or more threads wait forever for each other’s locks.

---

## 2️⃣ Why It Exists (Problem It Solves)

Deadlock usually happens when:

Thread 1 → holds Lock A → waits for Lock B  
Thread 2 → holds Lock B → waits for Lock A

Neither can proceed.

---

## 3️⃣ Code Example

👉 Deadlock Demo:

- [DeadlockExample.java](../../src/main/java/com/yourname/concurrency/interview/DeadlockExample.java)

---

## 4️⃣ What Happens Internally

Deadlock requires 4 conditions:

1. Mutual exclusion
2. Hold and wait
3. No preemption
4. Circular wait

If all 4 exist → deadlock possible.

---

## 5️⃣ How to Detect Deadlock

Use JVM tools:

jstack <pid>  
jconsole

They show thread states and lock ownership.

---

## 6️⃣ Interview Questions

- What are the 4 conditions of deadlock?
- How to prevent deadlock?
- What is lock ordering?
- How does tryLock help?
- Difference between deadlock and livelock?

---

## 7️⃣ Common Mistakes

❌ Locking in different order  
❌ Nested synchronized blocks carelessly  
❌ Ignoring timeout-based locking  
❌ Not using lock ordering strategy  