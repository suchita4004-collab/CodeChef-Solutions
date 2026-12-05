# CLGOPJP272

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T11:08:51.786Z  

```java
class Codechef {
    // static Method declaration with 'throws' keyword
    public static int convertStringToInt(String str) throws NumberFormatException {
        return Integer.parseInt(str);
    }

    public static void main(String[] args) {
        String nonNumericString = "abc";

        try {
            int result = convertStringToInt(nonNumericString);
            System.out.println("Converted value: " + result);
        } catch (NumberFormatException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP272)