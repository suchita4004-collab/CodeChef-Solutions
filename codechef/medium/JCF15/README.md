# JCF15

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Iterator

We already learned iterator allows you to access the elements of a collection one by one. Now, let's talk about the methods of the Iterator interface in Java. The Iterator interface has several methods that allow you to manipulate the elements of a collection. These methods are:

- hasNext() - This method returns true if the collection has more elements to iterate over.
- next() - This method returns the next element in the collection.
- remove() - This method removes the last element returned by the iterator from the collection.

These methods are incredibly useful when you're working with collections in Java. They allow you to easily iterate over a collection of data and perform various operations on it. Let's take a look at an example of code that works without using the Iterator interface:

```
ArrayList<String> names = new ArrayList<String>();
names.add("John");
names.add("Jane");
names.add("Bob");
for(int i = 0; i < names.size(); i++) {
    System.out.println(names.get(i));
}

```

In the above example, we're using a for loop to iterate over the ArrayList and print out each element in the collection. While this works, it's not the most efficient way to do things.

Now, let's take a look at the same code, but with the use of the Iterator interface:

```
ArrayList<String> names = new ArrayList<String>();
names.add("John");
names.add("Jane");
names.add("Bob");
Iterator<String> iterator = names.iterator();
while(iterator.hasNext()) {
    System.out.println(iterator.next());
}

```

Here, we're using the Iterator interface to iterate over the ArrayList and print out each element in the collection. As you can see, the code is much more concise and efficient. You can use iterators on any collections.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T13:55:06.086Z  

```java
// Click on Submit to check the output
import java.util.*;

class Codechef
{
	public static void main (String[] args)
	{
        ArrayList<String> names = new ArrayList<String>();
        
        names.add("John");
        names.add("Jane");
        names.add("Bob");
        
        Iterator<String> iterator = names.iterator();
        
        while(iterator.hasNext()) {
            System.out.println(iterator.next());
        }
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JCF15)