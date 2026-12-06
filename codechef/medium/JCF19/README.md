# JCF19

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Practice

--

 **Write a Java program to find common friends between two users in a social network** 

- Implement a method that takes two friend lists as input and returns a set of common friends using a LinkedHashSet.
- Iterate through the first user's friend list, checking each friend for existence in the second user's friend list.
- If a friend is found in both lists, add it to the LinkedHashSet of common friends.
- After iterating through all the friends in the first user's list, return the set of common friends.
- Print the set of common friends.

--

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T14:05:37.005Z  

```java
// Update the '_' to solve the problem
import java.util.*;
class Codechef {
    public static void main(String[] args) {
        // Create and populate the first user's friend list
        List<String> user1Friends = new ArrayList<>();
        user1Friends.add("Alice");
        user1Friends.add("Bob");
        user1Friends.add("Charlie");
        user1Friends.add("David");

        // Create and populate the second user's friend list
        List<String> user2Friends = new ArrayList<>();
        user2Friends.add("Bob");
        user2Friends.add("Eve");
        user2Friends.add("Alice");

        // Initialize a LinkedHashSet to store common friends
        Set<String> commonFriends = new LinkedHashSet<>();

        // Iterate through the friends in the first user's friend list
        for (String friend : user1Friends) {
            // Check if the friend exists in the second user's friend list
            if (user2Friends.contains(friend)) {
                // If the friend is found in both lists, add to the commonFriends set
                commonFriends.add(friend);
            }
        }

        // Print the set of common friends
        System.out.println("Common friends: " + commonFriends);
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JCF19)