# JCF18

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Practice

--

 **Write a program to do the following** 

- Create an ArrayList to store objects representing people.
- Each person object should have a name (String) and an age (int).
- Add 3 people to the ArrayList.
- Print out the names of all people in the ArrayList who are over the age of 25.

--

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:04:05.725Z  

```java
// Update the '_' to solve the problem
import java.util.*;
class Person {
    String name;
    int age;

    public Person(String personName, int personAge) {
        // Assign the provided name to the 'name' and 'age' variable
        name = personName;
        age = personAge;
    }

    public String getName() {
        // Return the name of the person
        return name;
    }

    public int getAge() {
        // Return the age of the person
        return age;
    }
}

class Codechef {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();  // Create an ArrayList to store Person objects

        // Create and add people to the ArrayList
        // Create a new Person object with name "Alice" and age 30, and add it to the ArrayList
        people.add(new Person("Alice", 30));
        people.add(new Person("Bob", 20)); 
        people.add(new Person("Charlie", 40));

        // Print names of people over the age of 25
        System.out.println("People over the age of 25:");
        for (Person person : people) {
            // Check if person's age is greater than 25 and print their names
            if (person.getAge() > 25) {
                System.out.println(person.getName());
            }
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JCF18)