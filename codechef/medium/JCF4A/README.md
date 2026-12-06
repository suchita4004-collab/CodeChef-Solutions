# JCF4A

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Practice - Linked List

 **Write a program to do the following:** 

- Create a LinkedList of integers with the following nodes: 5, 10, 15, 20.
- Find the middle node of the list and output it to the console.

 *Note:*  If there are two middle elements, output the second one.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T13:27:07.243Z  

```java
// Update the '_' to solve the problem
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<Integer>();
        list.add(5);
        list.add(10);
        list.add(15);
        list.add(20);
        int middle = list.get(list.size()/2);
        System.out.println(middle);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JCF4A)