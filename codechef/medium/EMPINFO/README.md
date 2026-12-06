# EMPINFO

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Employee Information

Create a class $Employee$ with the following data members:

- $empId$
- $name$
- $designation$
- $salary$

Implement a parameterized constructor to initialize these data members.

Also implement the member function $display()$ that prints the employee information in the required format.

The $main()$ function is already provided. You only need to implement the $Employee$ class. Do not modify the given $main()$ function.

### Input Format

The provided $main()$ function reads the following input:

- The first line contains an integer $empId$.
- The second line contains a string $name$.
- The third line contains a string $designation$.
- The fourth line contains an integer $salary$.
### Output Format

The $display()$ member function should print the employee information in the following format:

- Employee ID: <empId>
- Name: <name>
- Designation: <designation>
- Salary: <salary>
### Sample 1:
Input
Output

```
101
Rahul
Manager
75000
```

```
Employee ID: 101
Name: Rahul
Designation: Manager
Salary: 75000
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:30:28.983Z  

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

[View on CodeChef](https://www.codechef.com/problems/EMPINFO)