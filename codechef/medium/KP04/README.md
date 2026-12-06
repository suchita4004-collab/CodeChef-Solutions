# KP04

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Employee and Manager Hierarchy

Write a Java program to model an Employee and Manager hierarchy using multiple files. Create an `Employee` class with an employee number, name, and salary. Create a `Manager` class which is a subclass of the `Employee` class, having fields for department name and incentive. Create a main class named `Codechef` which will use these classes and display the gross salary.

### Requirements
- Employee.java: Create a public class Employee. Data members: empNo (int), name (String), salary (double). Include a parameterized constructor. Create getter methods.
- Manager.java: Create a public class Manager that extends Employee. Data members: deptName (String), incentive (double). Include a parameterized constructor using super. Create a method getGrossSalary() (salary + incentive).
- Codechef.java: Contains the main method. Read input, instantiate the Manager, and print details.
### Input Format

The input will be of 5 lines containing: `empNo`, `name`, `salary`, `deptName`, and `incentive`.

### Output Format

Print employee details in the following format: `Emp No: <empNo>, Name: <name>, Dept: <deptName>, Gross Salary: <gross_salary>`

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:35:09.558Z  

```cpp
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

[View on CodeChef](https://www.codechef.com/problems/KP04)