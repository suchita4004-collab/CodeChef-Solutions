# JCF6

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### HashSet

A HashSet is like a super cool bag that can hold a bunch of unique items, but it's not just any bag, it's a bag that uses a special algorithm to store the items in a way that makes it super easy to find them later.

Let's say you have a bunch of different colored marbles, and you want to put them in your Hashset. You can add each marble to the Hashset, and it will automatically use its algorithm and won't let you add the same color marble twice, because it only stores unique items!

Here's some example code to help you visualize how it works:

```
HashSet<String> marbles = new HashSet<String>();
marbles.add("Red");
marbles.add("Green");
marbles.add("Blue"); 
marbles.add("Red");

```

When you print it out, you'll notice that the duplicate marble is not added to the Hashset.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T12:56:22.492Z  

```java
// Click Submit to check the output
import java.util.HashSet;

class Codechef {
   public static void main(String[] args) {
      HashSet<String> marbles = new HashSet<String>();
      marbles.add("Red");
      marbles.add("Green");
      marbles.add("Blue"); 
      marbles.add("Red");
      System.out.println(marbles);
   }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JCF6)