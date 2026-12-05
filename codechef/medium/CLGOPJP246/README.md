# CLGOPJP246

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T06:03:37.560Z  

```java
interface TextFormatter {
    String format(String text);
}

class UpperCaseFormatter implements TextFormatter {
    public String format(String text){
        return text.toUpperCase();
        
    }
    
    
    
}

class ReverseFormatter implements TextFormatter {
 public String format(String text){
     return new
     StringBuilder(text).reverse().toString();
 }   
    
    
    
}

class Codechef {
    public static void main(String[] args) {
        String text = "Codechef";

        // Format the text using UpperCaseFormatter
        TextFormatter formatter = new UpperCaseFormatter();
        System.out.println(formatter.format(text));

        // Format the text using ReverseFormatter
        formatter = new ReverseFormatter();
        System.out.println(formatter.format(text));
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP246)