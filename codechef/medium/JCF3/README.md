# JCF3

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### ArrayList

ArrayList is like a bag that can hold an unlimited number of items. You can add or remove items from the bag as you please, and you can even sort them in any order you like.

The best part is, you don't have to specify the size of the bag beforehand. You can just keep adding items until the bag is full.

Here's how arraylists work:

 **Creating an ArrayList:** 

```
import java.util.ArrayList; // import the ArrayList class
ArrayList<String> codechef = new ArrayList<String>(); // Create an ArrayList object `Chef` of type `String`

```

 **Adding elements:** 

```
codechef.add("chef");
codechef.add("chefina"); // the first element will be "chef" and second will be "chefina"

```

 **Accessing elements:** 

```
codechef.get(0) // Refer to the index number of the element you need to access

```

 **Removing elements:** 

```
codechef.remove(0); // Refer to the index number of the element you need to remove

```

 **Changing elements:** 

```
codechef.set(0, "code"); // Changes the element in 0th index to "code"

```

 **Find size of an ArrayList:** 

```
codechef.size();

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T13:05:11.426Z  

```java
// Click on 'Submit' to view the results
// Click on 'Next' to proceed
import java.util.*;

class Codechef
{
	public static void main (String[] args)
	{
	    // Create an ArrayList
		ArrayList<String> codechef = new ArrayList<>();
		
		// Add elements
		codechef.add("chef");
        codechef.add("chefina");
        System.out.println("ArrayList with 2 Strings: " + codechef);
        
        // Access element
        System.out.println("First element of the ArrayList: " + codechef.get(0));
        
        // Remove element
        codechef.remove(0);
        System.out.println("First element removed: " + codechef);
        
        // Change element
        codechef.set(0, "code");
        System.out.println("First element changed to: " + codechef.get(0));
        
        // size of the ArrayList
        System.out.print("Size of/number of elements in the ArrayList: " + codechef.size());
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JCF3)