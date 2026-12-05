# CLGOPJP249

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Dot Operator in Nested Classes

In Java, what is the significance of the dot operator (.) in the context of nested classes?

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T06:07:58.524Z  

```cpp
class School {
    public static class Student {
        private String name;

        public Student(String name) {
            this.name = name;
        }

        public void display() {
            System.out.println(name);
        }
    }

    private String schoolName;
    private Student student;

    public School(String schoolName, Student student) {
        this.schoolName = schoolName;
        this.student = student;
    }

    public void displaySchoolInfo() {
        System.out.println(schoolName);
        student.display();
    }
}

class Codechef {
    public static void main(String[] args) {
        School.Student student = new School.Student("Alice");
        School school = new School("ABC School", student);

        school.displaySchoolInfo();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP249)