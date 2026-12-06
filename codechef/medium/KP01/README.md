# KP01

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Mobile Directory Search using Method Overloading

Create a class `Mobile` that stores the following details:

- Company Name (String)
- Mobile Number (String)
- Cost (double)

You are required to implement  **method overloading**  to perform search operations:

- Search mobile number using company name.
- Search company name using mobile number.
### Requirements
- Create a class Mobile with: Data members: companyName mobileNumber cost
- Implement overloaded methods: search(String companyName) - returns mobile number search(long mobileNumber) - returns company name
- Store multiple mobile objects in a collection (array or ArrayList).
- If the search key is not found, print: "Not Found"
### Input Format
- The first line of input contains an integer $N$ — number of mobile records.
- The next $N$ lines each contain three space-separated strings: companyName mobileNumber cost
- The next line contains integer $Q$ — number of queries.
- The next $Q$ lines contain:
- 1 companyName - search by company name
- 2 mobileNumber - search by mobile number
### Output Format
- For each query: If type 1: print mobile number If type 2: print company name If not found: print "Not Found"
### Constraints
- $1 \leq N \leq 10^5$
- $1 \leq Q \leq 10^5$
- Mobile number will be unique
- Company name is case-sensitive
- Cost is a positive decimal value
### Sample 1:
Input
Output

```
3
Samsung 9876543210 20000
Apple 9123456780 80000
Nokia 9988776655 15000
3
1 Samsung
2 9123456780
1 OnePlus

```

```
9876543210
Apple
Not Found
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:33:01.352Z  

```java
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

[View on CodeChef](https://www.codechef.com/problems/KP01)