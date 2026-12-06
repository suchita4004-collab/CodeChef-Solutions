# PALCHECK

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Palindrome Check

Write a program to determine whether a given string `S` is a palindrome. A palindrome is a string that reads the same forwards and backwards.

### Input Format

A single line containing a string `S`. The string will consist of lowercase English letters.

### Output Format

Print "True" if the given string `S` is a palindrome, and "False" otherwise.

### Constraints

$1 ≤ |S| ≤ 10^6$

### Sample 1:
Input
Output

```
racecar
```

```
True
```

### Sample 2:
Input
Output

```
micro
```

```
False
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:29:23.337Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		String s = sc.next();
		int l = 0, r = s.length() - 1;
		boolean isPal = true;

		while(l < r){
			if(s.charAt(l) != s.charAt(r)){
				isPal = false;
				break;
			}
			l++;
			r--;
		}

		System.out.println(isPal ? "True" : "False");
	}
}

```

---

[View on CodeChef](https://www.codechef.com/problems/PALCHECK)