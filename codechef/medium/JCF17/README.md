# JCF17

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Practice

--

 **Write a program to do the following** 

- Create a LinkedList called "contacts" containing a few initial contact names sorted in alphabetical order.
- Add a new contact name (String) called "newContact".
- Create a ListIterator to iterate through the contact list.
- Find the correct position to insert the new contact (keeping the list in alphabetical order) using the ListIterator.
- Insert the new contact at the correct position using the ListIterator's add() method.
- Display the updated contact list.

--

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:40:48.790Z  

```java
import java.util.*;

class Codechef {

    public static void main(String[] args) {
        LinkedList<String> contacts = new LinkedList<>();

        // Adding initial contacts
        contacts.add("Alice");
        contacts.add("Bob");
        contacts.add("Charlie");

        // New contact to be inserted
        String newContact = "Barbara";

        // Creating a ListIterator to iterate through the contact list
        ListIterator<String> iterator = contacts.listIterator();

        // Finding the correct position to insert the new contact
        while (iterator.hasNext()) {
            int comparison = iterator.next().compareTo(newContact);

            if (comparison == 0) {
                System.out.println("The contact already exists.");
                break;
            } else if (comparison > 0) {
                iterator.previous(); // Move the iterator back
                iterator.add(newContact);
                break;
            }
        }

        if (!iterator.hasNext()) {
            iterator.add(newContact);
        }

        // Displaying the updated contact list
        System.out.println("Updated Contact List:");
        for (String contact : contacts) {
            System.out.println(contact);
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JCF17)