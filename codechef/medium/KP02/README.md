# KP02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Book Package Implementation and Usage

Create a package `bookpack` that contains a class `Book` which stores the following details:

- Book Name (String)
- Price (double)
- Author Name (String)

You are required to demonstrate  **Java package creation and usage**  by importing the package into another class and creating objects of the `Book` class.

### Requirements
- Create a package bookpack in file Book.java
- Inside the package, create a class Book with: Data members: bookName price authorName
- Implement: A constructor to initialize all values A method display() to print book details in the format: bookName $price authorName
- Create a separate class in file Codechef.java (main class) to: Import the package using import bookpack.*; Create multiple objects of Book Call display() for each object
### Input Format
- The first line contains an integer $N$ — number of books.
- The next $N$ lines each contain: bookName price authorName
### Output Format
- Print details of all books using the format: bookName $price authorName
### Constraints
- $1 \leq N \leq 10^5$
- $0 \leq price \leq 10^9$
- Book names and author names contain no spaces
### Sample 1:
Input
Output

```
3
JavaBasics 500 John
Python101 700 Alice
DSA 900 Bob

```

```
JavaBasics $500 John
Python101 $700 Alice
DSA $900 Bob

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:33:33.710Z  

```cpp
import java.util.*;
import java.lang.*;
import java.io.*;

class Mobile {
    String companyName;
    long mobileNumber;
    double cost;

    Mobile(String companyName, long mobileNumber, double cost) {
        this.companyName = companyName;
        this.mobileNumber = mobileNumber;
        this.cost = cost;
    }

    // Overloaded method: search by company name
    public String search(String companyName) {
        if (this.companyName.equals(companyName)) {
            return String.valueOf(mobileNumber);
        }
        return null;
    }

    // Overloaded method: search by mobile number
    public String search(long mobileNumber) {
        if (this.mobileNumber == mobileNumber) {
            return companyName;
        }
        return null;
    }
}

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        List<Mobile> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            long number = sc.nextLong();
            double cost = sc.nextDouble();
            list.add(new Mobile(name, number, cost));
        }

        int q = sc.nextInt();

        while (q-- > 0) {
            int type = sc.nextInt();

            if (type == 1) {
                String name = sc.next();
                boolean found = false;

                for (Mobile m : list) {
                    String res = m.search(name);
                    if (res != null) {
                        System.out.println(res);
                        found = true;
                        break;
                    }
                }

                if (!found) System.out.println("Not Found");

            } else if (type == 2) {
                long number = sc.nextLong();
                boolean found = false;

                for (Mobile m : list) {
                    String res = m.search(number);
                    if (res != null) {
                        System.out.println(res);
                        found = true;
                        break;
                    }
                }

                if (!found) System.out.println("Not Found");
            }
        }

        sc.close();
	}
}
```

---

[View on CodeChef](https://www.codechef.com/problems/KP02)