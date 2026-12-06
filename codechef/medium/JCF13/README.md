# JCF13

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### for-each loop

A for-each loop is a shorthand way of iterating through a collection of data. It's a more concise and readable way of writing a loop that iterates through all the elements of a collection.

To give you an idea of how this works, let's take a look at some code.

Suppose we have an ArrayList of String objects named "names". Here's how we might iterate through it without using the for-each loop:

```
ArrayList<String> names = new ArrayList<String>();
names.add("Alice");
names.add("Bob");
names.add("Charlie");
names.add("Dave");

for(int i = 0; i < names.size(); i++) {
  String name = names.get(i);
  System.out.println(name);
}

```

Now, let's see how we can use the for-each loop to accomplish the same thing:

```
ArrayList<String> names = new ArrayList<String>();
names.add("Alice");
names.add("Bob");
names.add("Charlie");
names.add("Dave");

for(String name : names) {
  System.out.println(name);
}

```

As you can see, the for-each loop is a much simpler and cleaner way of iterating through a collection of elements. It also saves you the trouble of having to write out the size of the collection.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T12:58:37.168Z  

```java
// Click Submit to check the output
import java.util.*;

class Codechef
{
	public static void main (String[] args)
	{
        ArrayList<String> names = new ArrayList<String>();
        
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("Dave");
        
        for(String name : names) {
            System.out.println(name);
        }
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JCF13)