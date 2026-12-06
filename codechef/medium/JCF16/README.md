# JCF16

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T13:55:08.495Z  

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

[View on CodeChef](https://www.codechef.com/problems/JCF16)