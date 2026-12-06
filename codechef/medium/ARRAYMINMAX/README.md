# ARRAYMINMAX

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Maximum and Minimum in an Array

Given an array of $N$ integers, find the maximum and minimum element present in the array.

Print the maximum element followed by the minimum element.

### Input Format
- The first line contains a single integer $N$.
- The second line contains $N$ space-separated integers representing the array $A$.
### Output Format

Print the maximum element on the first line.

Print the minimum element on the second line.

### Constraints
- $1 \le N \le 10^5$
- $-10^9 \le A_i \le 10^9$
### Sample 1:
Input
Output

```
5
8 2 15 4 9
```

```
15
2
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:31:36.583Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);

		int N = sc.nextInt();

		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;

		for(int i = 0; i < N; i++)
		{
			int x = sc.nextInt();

			if(x > max)
				max = x;

			if(x < min)
				min = x;
		}

		System.out.println(max);
		System.out.println(min);
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/ARRAYMINMAX)