# 21 - Fix a Race Condition

## 1️⃣ Concept Explanation (Simple)

A race condition happens when:

Multiple threads modify shared data without synchronization.

Result depends on thread scheduling.

---

## 2️⃣ Why It Exists (Problem It Solves)

The operation:

count++

Is NOT atomic.

It consists of:
1. Read
2. Modify
3. Write

Two threads can interleave and overwrite each other.

---

## 3️⃣ Code Example

👉 Broken Version:

- [RaceConditionDemo.java](../../src/main/java/com/yourname/concurrency/interview/RaceConditionDemo.java)

👉 Fixes inside:
- synchronized
- AtomicInteger

---

## 4️⃣ What Happens Internally

Without synchronization:

Thread A reads 5  
Thread B reads 5  
Thread A writes 6  
Thread B writes 6

Lost update occurs.

Using synchronized:
- Only one thread enters critical section

Using AtomicInteger:
- Uses CAS (Compare-And-Swap)
- Lock-free atomic operation

---

## 5️⃣ Interview Questions

- Why is ++ not atomic?
- What is CAS?
- Difference between synchronized and AtomicInteger?
- When would you prefer LongAdder?

---

## 6️⃣ Common Mistakes

❌ Assuming primitive operations are atomic  
❌ Synchronizing only writes but not reads  
❌ Ignoring memory visibility  
❌ Using volatile instead of synchronized for compound operations  