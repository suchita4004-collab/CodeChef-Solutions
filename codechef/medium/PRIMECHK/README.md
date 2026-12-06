# PRIMECHK

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Check Prime Number

 **Long Answer - 5 marks.** 

Given an integer $N$, determine whether it is a prime number.

A prime number is a positive integer greater than $1$ that has exactly two distinct positive divisors: $1$ and itself.

### Input Format
- The first and only line contains a single integer $N$.
### Output Format

Print  **"Prime"**  if $N$ is a prime number. Otherwise, print  **"Not Prime"**.

### Constraints
- $1 \le N \le 10^9$
### Sample 1:
Input
Output

```
17
```

```
Prime
```

## Solution

**Language:** Python  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:27:25.584Z  

```py

N = int(input())

if N <= 1:
    print("Not Prime")
else:
    prime = True
    i = 2

    while i * i <= N:
        if N % i == 0:
            prime = False
            break
        i += 1

    if prime:
        print("Prime")
    if not prime:
        print("Not Prime")

```

---

[View on CodeChef](https://www.codechef.com/problems/PRIMECHK)