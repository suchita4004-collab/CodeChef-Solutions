# NUMSPATTERN

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Number Triangle Pattern

Given an integer $N$, print a number triangle pattern consisting of $N$ rows.

For each row $i$ where $1 \le i \le N$, print the numbers from $1$ to $i$ without any spaces.

For example, if $N = 5$, the output is:

```
1
12
123
1234
12345

```

### Input Format
- The first and only line contains a single integer $N$.
### Output Format

Print the required number triangle pattern consisting of $N$ rows.

### Constraints
- $1 \le N \le 100$
### Sample 1:
Input
Output

```
4
```

```
1
12
123
1234
```

## Solution

**Language:** c_cpp  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:29:39.104Z  

```c_cpp
#include <stdio.h>

int main() {
    int N;

    scanf("%d", &N);

    for (int i = 1; i <= N; i++) {
        for (int j = 1; j <= i; j++) {
            printf("%d", j);
        }
        printf("\n");
    }

    return 0;
}
```

---

[View on CodeChef](https://www.codechef.com/problems/NUMSPATTERN)