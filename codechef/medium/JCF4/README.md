# JCF4

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### LinkedList

Imagine you have a task list that you want to organize in order of priority. You start with a blank piece of paper and write down the first task on your list: "Finish report". This is the starting point of your LinkedList. You then write down the next task on your list: "Call client". You draw an arrow from "Finish report" to "Call client" to indicate that "Call client" comes after "Finish report" in the list. You continue to add tasks to the list in order of priority, drawing arrows to connect the tasks in the list.

This is similar to how a LinkedList works in Java. Each task in the list is called a node and contains a reference to the next task in the list. The first task in the list is called the head, and the last task is called the tail.

Here's some important methods of Java LinkedList:

 **add(element)** : adds an element to the end of the list.

```
LinkedList<String> myList = new LinkedList<String>(); // Creates a LinkedList
myList.add("Finish Report");

```

 **addFirst(element)** : adds an element to the beginning of the list.

```
myList.addFirst("Finish Report");

```

 **addLast(element)** : adds an element to the end of the list (same as add method).

```
myList.addLast("Finish Report");

```

 **remove()** : removes and returns the first element of the list.

```
String firstElement = myList.remove();

```

 **removeFirst()** : removes and returns the first element of the list (same as remove method).

```
String firstElement = myList.removeFirst();

```

 **removeLast()** : removes and returns the last element of the list.

```
String lastElement = myList.removeLast();

```

 **set(index, element)** : replaces the element at the specified index with the specified element.

```
myList.set(1, "Send Email");

```

These are just a few of the many methods available in Java LinkedList, but they are some of the most commonly used ones.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T13:26:18.394Z  

```java
// Submit to check the output
import java.util.*;

class Codechef
{
	public static void main (String[] args)
	{
        LinkedList<String> myList = new LinkedList<String>();
        myList.add("Finish Report");
        myList.addFirst("Call Client");
        myList.addLast("Send Email");
        System.out.println(myList);
        
        String Element = myList.remove();
        System.out.println(Element);
        myList.addFirst("Call Client");
        

        String firstElement = myList.removeFirst();
        System.out.println(firstElement);
        
        
        String lastElement = myList.removeLast();
        
        myList.set(0, "Send Email"); // "Finish Report" is replaced with "Send Email"
        
        System.out.println(myList);

	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JCF4)