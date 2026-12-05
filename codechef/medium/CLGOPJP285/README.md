# CLGOPJP285

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Exception Handling in Student Grading System

You are tasked with creating a Java program that manages a student grading system and handles exceptions using nested try-catch blocks.

- Create a Java program that performs the following tasks: Define a class Student with the following attributes: name (a string): The name of the student. score (an integer): The student's score on an exam. Implement member functions for the following operations: getName(): Returns the name of the student. getScore(): Returns the student's score.
- In the main program: Create a Student object with predefined values for the student's name and score. For example, create a student named "Alice" with a score of -90. Use nested try-catch blocks to handle the following scenarios: Innermost try-catch (specific exception handling): Use an inner try-catch block to catch exceptions related to invalid scores. If the student's score is not within the valid range (0-100), throw an exception of type IllegalArgumentException with the message "Invalid score." Outermost try-catch (general exception handling): Use an outermost try-catch block to catch any unhandled exceptions and display "An unknown error occurred.".
- Display the student's name and score if they are valid or handle exceptions gracefully and provide meaningful error messages.
### Task

Complete both the catch blocks to handles exceptions using nested try-catch blocks.

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T19:11:03.565Z  

```java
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

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP285)