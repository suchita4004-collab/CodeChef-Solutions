# KP03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Creating Interfaces in Java

Create an interface `A` that declares two methods to handle displaying data and printing a pattern. You are required to implement this interface in another class named `MyClass`.

### Requirements
- Create an interface A with: void display(): to display the variables of the implementing class. void print_pattern(int n): to print a specific pattern of size n.
- Create a class MyClass that implements interface A with: Data members: name (String) age (int) The display() method must print: "Name: <name>, Age: <age>" The print_pattern(int n) method must print a right-angled triangle pattern of stars (*) separated by spaces, of height n.
### Input Format
- The first line of input contains a string — the name.
- The second line of input contains an integer — the age.
- The third line of input contains an integer $N$ — the height of the star pattern.
### Output Format
- First, call the display() method to print the class variables.
- Next, call the print_pattern(int n) method to print the pattern of height $N$.
### Constraints
- $1 \leq \text{Length of name} \leq 100$
- $1 \leq \text{age} \leq 120$
- $1 \leq N \leq 100$
- The name can contain spaces.
### Sample 1:
Input
Output

```
Alice
25
3
```

```
Name: Alice, Age: 25
* 
 **  
 **  *
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:34:36.995Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

// Interface A definition
interface A {
    void display();
    void print_pattern(int n);
}

// MyClass implementing interface A
class MyClass implements A {
    private String name;
    private int age;

    // Constructor to initialize variables
    public MyClass(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Implementing the display method
    @Override
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // Implementing the print_pattern method
    @Override
    public void print_pattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        
        // Reading inputs
        if(sc.hasNextLine()) {
            String name = sc.nextLine();
            int age = sc.nextInt();
            int n = sc.nextInt();
            
            // Creating object and calling interface methods
            MyClass obj = new MyClass(name, age);
            obj.display();
            obj.print_pattern(n);
        }
        
        sc.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/KP03)