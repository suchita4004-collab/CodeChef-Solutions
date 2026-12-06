# KP09

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Multithreading in Java

Write a Java program to set the priority of two threads and check which thread executes first.

 *Note: In real-world Java applications, thread scheduling is OS-dependent and setting thread priorities only acts as a hint to the thread scheduler, which means the execution order is inherently non-deterministic. To make this problem evaluable on a competitive programming platform, you must simulate the priority check: compare the priorities explicitly, print them, and enforce the execution order using `join()` so the higher priority thread fully executes before the lower priority one.* 

### Requirements
- Thread 1 (SquareThread): Extends the Thread class. Takes an integer X through its constructor. Calculates and prints: "Square of <X> is: <X^2>"
- Thread 2 (CubeThread): Implements the Runnable interface. Takes an integer Y through its constructor. Calculates and prints: "Cube of <Y> is: <Y^3>"
- Main Class (Codechef): Read four integers: X, P1 (priority for Thread 1), Y, and P2 (priority for Thread 2). Instantiate both threads. Use setPriority() to assign P1 to Thread 1 and P2 to Thread 2. Use getPriority() to print their assigned priorities. Compare the priorities: If P1 >= P2, start Thread 1, wait for it to finish using join(), then start Thread 2 and wait for it to finish. If P2 > P1, start Thread 2, wait for it to finish, then start Thread 1 and wait for it to finish.
### Input Format

A single line containing four space-separated integers: `X P1 Y P2`.

### Output Format

4 lines of output:

- Thread 1 (Square) Priority: <P1>
- Thread 2 (Cube) Priority: <P2>
- Output of the thread that executes first (higher priority).
- Output of the thread that executes second (lower priority).
### Constraints
- $-100 \leq X, Y \leq 100$
- $1 \leq P1, P2 \leq 10$ (Valid Java thread priorities range from 1 to 10)
### Sample 1:
Input
Output

```
5 10 4 5
```

```
Thread 1 (Square) Priority: 10
Thread 2 (Cube) Priority: 5
Square of 5 is: 25
Cube of 4 is: 64
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:38:54.674Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

// Thread 1: Extending the Thread class
class SquareThread extends Thread {
    private int x;

    public SquareThread(int x) {
        this.x = x;
    }

    @Override
    public void run() {
        int result = x * x;
        System.out.println("Square of " + x + " is: " + result);
    }
}

// Thread 2: Implementing the Runnable interface
class CubeThread implements Runnable {
    private int y;

    public CubeThread(int y) {
        this.y = y;
    }

    @Override
    public void run() {
        int result = y * y * y;
        System.out.println("Cube of " + y + " is: " + result);
    }
}

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int x = sc.nextInt();
            int p1 = sc.nextInt();
            int y = sc.nextInt();
            int p2 = sc.nextInt();
            
            SquareThread t1 = new SquareThread(x);
            Thread t2 = new Thread(new CubeThread(y));
            
            // Set priorities
            t1.setPriority(p1);
            t2.setPriority(p2);
            
            // Display priorities
            System.out.println("Thread 1 (Square) Priority: " + t1.getPriority());
            System.out.println("Thread 2 (Cube) Priority: " + t2.getPriority());
            
            try {
                // Check which thread has higher priority and execute it first
                if (t1.getPriority() >= t2.getPriority()) {
                    t1.start();
                    t1.join();
                    
                    t2.start();
                    t2.join();
                } else {
                    t2.start();
                    t2.join();
                    
                    t1.start();
                    t1.join();
                }
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }
        }
        
        sc.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/KP09)