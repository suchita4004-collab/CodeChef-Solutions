# CLGOPJP209

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Animal Class

Suppose you are designing a basic system to model different types of animals. There are two types of animals: Animal and Dog. Each animal has an attribute called name.

- Create a base class Animal with a property name (a string).
- Create a class Dog that inherits from Animal. The Dog class should have an additional property breed (a string) to represent the breed of the dog.
- In the main function, create an instance of the Dog class, set its name and breed properties, and then display the name and breed of the dog.

Ensure that the base class Animal and the derived class Dog are correctly designed and that the properties are inherited and initialized properly.

### Task

Given name and breed of dog as input, use display function to print the information of dog.

### Input Format
- First line contain the name of the dog.
- Second line contain the breed of the dog.
### Output Format
- Print name of the dog on first line.
- Print breed of the dog on second line.
### Sample 1:
Input
Output

```
Buddy
Retriever
```

```
Buddy
Retriever
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T14:26:11.504Z  

```java
import java.util.Scanner;

// Base class Animal
class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }
}

// Derived class Dog
class Dog extends Animal {
    String breed;

    Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }

    void displayInfo() {
        System.out.println(name);
        System.out.println(breed);
    }
}

class Codechef {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Read input for name and breed
        String name = scanner.next();
        String breed = scanner.next();

        // Create a Dog object
        Dog myDog = new Dog(name, breed);

        // Display information about the Dog
        myDog.displayInfo();

        scanner.close();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP209)