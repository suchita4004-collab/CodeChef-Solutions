# JCF12A

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### TreeMap

Think of a TreeMap as a magical tool that helps you organize data in a tree-like structure. It allows you to store key-value pairs, just like a regular Map, but with a twist - the keys are sorted in a specific order. This means you can easily access, search, and manipulate the data based on the keys.

Let me give you an example. Say you have a list of students and their corresponding grades. You can create a TreeMap with the student names as keys and their grades as values. Now, you can easily find the grade of any student by searching for their name in the TreeMap.

Here's some code to demonstrate how TreeMap works:

```
Map<String, Integer> grades = new TreeMap<>();
grades.put("Alice", 90);
grades.put("Bob", 80);
grades.put("Charlie", 70);

// To get Alice's grade:
int aliceGrade = grades.get("Alice");

```

The keys here will be sorted in alphabetic order, making it easy to search for a specific key.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T12:58:15.890Z  

```java
// Click Submit to check the output
import java.util.*;

class Codechef
{
	public static void main (String[] args)
	{
        Map<String, Integer> grades = new TreeMap<>();
        
        grades.put("Alice", 90);
        grades.put("Charlie", 80);
        grades.put("Bob", 70);
        
        int aliceGrade = grades.get("Alice");
        System.out.println(aliceGrade);
        // Notice how the map is sorted
        System.out.println(grades);
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JCF12A)