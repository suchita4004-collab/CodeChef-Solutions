# KP05

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Exception Handler

Write a Java program to accept two inputs, `a` and `b`, and compute their division (`a / b`). Since competitive programming platforms use standard input instead of command-line arguments, you will read a single line of input, split it into an array of strings (to simulate command-line arguments), and process them.

You are required to handle all possible system-defined exceptions that might occur during this operation and print specific error messages.

### Requirements
- Read a single line of input and split it by spaces to simulate an args array.
- Parse the first two elements of the array into integers a and b.
- Print the integer division of a / b.
- Use a try-catch block to handle the following exceptions: ArithmeticException: If division by zero occurs, print "ArithmeticException: / by zero" NumberFormatException: If the inputs are not valid integers, print "NumberFormatException: Invalid input" ArrayIndexOutOfBoundsException: If fewer than two arguments are provided, print "ArrayIndexOutOfBoundsException: Not enough arguments"
### Input Format

A single line containing space-separated values (could be valid integers, text, or just a single value).

### Output Format

Print the integer result of `a / b`, or the corresponding exception message if an error occurs.

### Constraints
- $-10^5 \leq a, b \leq 10^5$
### Sample 1:
Input
Output

```
10 2
```

```
5
```

### Sample 2:
Input
Output

```
15 0
```

```
ArithmeticException: / by zero
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:35:39.247Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        
        try {
            if (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                
                // Handle empty input line
                if (line.isEmpty()) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                
                // Simulate command line arguments
                String[] inputArgs = line.split("\\s+");
                
                if (inputArgs.length < 2) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                
                int a = Integer.parseInt(inputArgs[0]);
                int b = Integer.parseInt(inputArgs[1]);
                
                int result = a / b;
                System.out.println(result);
            } else {
                throw new ArrayIndexOutOfBoundsException();
            }
            
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: / by zero");
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: Invalid input");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: Not enough arguments");
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/KP05)