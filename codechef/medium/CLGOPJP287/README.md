# CLGOPJP287

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Multiple Choice Question

What is the scope of variables declared inside an inner try block in a nested try-catch structure?

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T19:11:28.647Z  

```cpp
import java.util.*;

class Student {
    private String name;
    private int score;

    public Student(String studentName, int studentScore) {
        name = studentName;
        score = studentScore;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
}

class Codechef {
    public static void main(String[] args) {
        try {
            // Create a Student object with predefined values
            Student student = new Student("Alice", -90);

            try {
                // Check if the student's score is within the valid range (0-100)
                if (student.getScore() < 0 || student.getScore() > 100) {
                    throw new IllegalArgumentException("Invalid score.");
                }

                // Display student information if the score is valid
                System.out.println("Student Name: " + student.getName());
                System.out.println("Student Score: " + student.getScore());

            } catch (IllegalArgumentException e) {
                // Handle specific exception (Invalid score)
               System.out.println(e.getMessage()); 
            }

        } catch (Exception e) {
            System.out.println("An unkonown error occured.");// Handle any other unknown exceptions
            
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP287)