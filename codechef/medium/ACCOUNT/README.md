# ACCOUNT

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:30:44.099Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Employee
{
    int empId;
    String name;
    String designation;
    int salary;

    Employee(int empId, String name, String designation, int salary)
    {
        this.empId = empId;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    void display()
    {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);
    }
}

class Codechef
{
    public static void main(String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);

        int empId = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();
        String designation = sc.nextLine();
        int salary = sc.nextInt();

        Employee emp = new Employee(empId, name, designation, salary);

        emp.display();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/ACCOUNT)