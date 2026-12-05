# CLGOPJP303

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Multiple Choice Question

How can a thread check if it has been interrupted using the isInterrupted() method?

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T11:42:36.077Z  

```cpp
class Codechef {
    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread 1: " + i);
                Thread.yield(); // Suggest yielding CPU time
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread 2: " + i);
                Thread.yield(); // Suggest yielding CPU time
            }
        });

        thread1.start();
        thread2.start();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP303)