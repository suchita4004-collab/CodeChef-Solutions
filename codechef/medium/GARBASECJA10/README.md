# GARBASECJA10

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### MCQ

What happens in the following code?

```
Product product = new Product("Laptop", 55000);

product = new Product("Mobile", 25000);

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T14:14:43.276Z  

```cpp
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

[View on CodeChef](https://www.codechef.com/problems/GARBASECJA10)