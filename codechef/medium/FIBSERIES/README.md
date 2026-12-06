# FIBSERIES

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### first N Fibonacci

Write a program to generate the series of first `N` Fibonacci numbers.

### Input Format

A single integer `N`, the number of Fibonacci terms to generate.

### Output Format

Print the first `N` Fibonacci numbers separated by spaces.

### Constraints
- $1 ≤ N ≤ 40$
### Sample 1:
Input
Output

```
5
```

```
0 1 1 2 3
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:29:10.237Z  

```java
import java.io.*;
import java.util.*;

public class Main {
    public static void generateFibonacci(int n, PrintWriter out) {
        int first = 0, second = 1, next;

        if (n <= 0) return;

        out.print(first);
        if (n > 1) out.print(" " + second);

        for (int i = 3; i <= n; i++) {
            next = first + second;
            out.print(" " + next);
            first = second;
            second = next;
        }
        out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        generateFibonacci(n, new PrintWriter(System.out, true));
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/FIBSERIES)