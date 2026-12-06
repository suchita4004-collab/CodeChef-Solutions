# KP10

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Fetch Currently Executing Thread

Write a Java program to fetch the currently executing thread, print its initial name and priority, change its name based on the given input (e.g., to "java thread"), and finally display the updated details of the current thread.

 *Note: Since standard `Thread.toString()` can output platform-dependent thread groups (like `main` locally vs `run` on online judges), we will explicitly print the name and priority to ensure consistent output for test cases.* 

### Requirements
- Use Thread.currentThread() to get a reference to the main thread.
- Print its initial name using getName() and its priority using getPriority().
- Read a string from standard input to use as the new thread name.
- Change the name of the current thread using setName().
- Display the updated details of the thread explicitly.
### Input Format

A single line containing a string — the new name for the thread (e.g., `java thread`).

### Output Format

3 lines of output:

- Initial Name: <initial_name>
- Initial Priority: <initial_priority>
- Updated Thread Details - Name: <new_name>, Priority: <priority>
### Constraints
- $1 \leq \text{Length of new name} \leq 100$
- The input string can contain spaces.
### Sample 1:
Input
Output

```
java thread
```

```
Initial Name: main
Initial Priority: 5
Updated Thread Details - Name: java thread, Priority: 5
```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:40:14.092Z  

```cpp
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

[View on CodeChef](https://www.codechef.com/problems/KP10)