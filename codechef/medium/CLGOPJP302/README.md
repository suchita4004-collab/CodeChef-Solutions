# CLGOPJP302

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Multiple Choice Question

Which of the following statements about the yield() method is true?

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T11:42:22.061Z  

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

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP302)