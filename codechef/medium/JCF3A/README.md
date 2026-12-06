# JCF3A

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Practice - ArrayList

--

 **Write a program that does the following** 

- Create an ArrayList of integers, add the elements [12, 25, 34, 46] to it
- Remove the number 25 from the ArrayList
- Print the final ArrayList

--

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T13:26:08.155Z  

```java
// Update the '_' to solve the problem
import java.util.*;

class Codechef {
    public static void main(String[] args) {
        // Create an ArrayList of integers
        ArrayList<Integer> numbers = new ArrayList<>();

        // Add elements to the ArrayList
        numbers.add(12);
        numbers.add(25);
        numbers.add(34);
        numbers.add(46);

        // Remove element equal to 25
        for (int i = 0; i<numbers.size(); i++) {
            if (numbers.get(i) == 25) {
                numbers.remove(i);
                break;
            }
        }
        
        System.out.println(numbers);
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/JCF3A)