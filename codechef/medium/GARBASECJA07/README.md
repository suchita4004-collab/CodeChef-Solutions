# GARBASECJA07

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Practice Problem - Replace a Product Object

In Java, an object becomes eligible for Garbage Collection when no reference points to it.

In this problem, you will create a `Product` object using the details provided as input. Then, you will replace it with another `Product` object using the same reference variable.

When the reference is reassigned, the first `Product` object becomes unreachable and is eligible for Garbage Collection.

Complete the given program to:

- Read the name and price of two products.
- Create a Product object using the first product's details.
- Print the first product's details.
- Reassign the same reference variable to a new Product object using the second product's details.
- Print the second product's details.
- Request Garbage Collection using System.gc().
- Print a confirmation message.
### Input Format

The first line contains the name of the first product.

The second line contains the price of the first product.

The third line contains the name of the second product.

The fourth line contains the price of the second product.

### Output Format

Print the first product's details:

```
Product: <name>, Price: <price>

```

Print the second product's details in the same format.

Finally, print:

Garbage Collection requested

### Sample 1:
Input
Output

```
Laptop
55000
Mobile
25000
```

```
Product: Laptop, Price: 55000
Product: Mobile, Price: 25000
Garbage Collection requested
```

### Sample 2:
Input
Output

```
Keyboard
1500
Mouse
800
```

```
Product: Keyboard, Price: 1500
Product: Mouse, Price: 800
Garbage Collection requested
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T14:13:35.079Z  

```java
import java.util.Scanner;

class Product {
    String name;
    int price;

    Product(String name, int price) {
        this.name = name;
        this.price = price;
    }


void display() {
    System.out.println("Product: "+ name +",Price: "+price);
   }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String firstName = sc.nextLine();
        int firstPrice = sc.nextInt();
        sc.nextLine();

        String secondName = sc.nextLine();
        int secondPrice = sc.nextInt();
        Product product = new Product(firstName,firstPrice);

        System.out.println("Product: " + product.name + ", Price: " + product.price);

        product = new Product(secondName,secondPrice);

        System.out.println("Product: "+ product.name + ", Price: " + product.price);

        System.gc();

        System.out.println("Garbage Collection requested");

        sc.close();
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/GARBASECJA07)