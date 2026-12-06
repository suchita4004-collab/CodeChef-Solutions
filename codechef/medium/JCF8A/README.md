# JCF8A

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Practice - Set Interface

--

 **Write a program using appropriate Set Interface to do the following** 

- Create a program that takes two ArrayLists of integers from user of size 4 each.
- Return their union (all the unique elements in both ArrayLists).
- Sort the union arraylist in ascending order.
- Print the updated ArrayList

--

### Sample 1:
Input
Output

```
1 1 3 4
4 5 2 6
```

```
Union of the lists: [1, 2, 3, 4, 5, 6]
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T13:46:25.068Z  

```java
// Update the '_' to solve the problem
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int size = 4;
        
        ArrayList<Integer> list1 = new ArrayList<>();
        for (int i = 0; i < size; i++) {
         list1.add(read.nextInt());
        }
        
        ArrayList<Integer> list2 = new ArrayList<>();
        for (int i = 0; i < size; i++) {
         list2.add(read.nextInt());
        }
        
        Set<Integer> set =new HashSet<>();
        set.addAll(list1);
        set.addAll(list2);
        
        ArrayList<Integer> union = new ArrayList<>(set);
        Collections.sort(union);
        
        System.out.println("Union of the lists: " + union);
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/JCF8A)