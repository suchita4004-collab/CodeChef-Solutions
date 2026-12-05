# CLGOPJP264

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Dynamic Method Dispatch Behavior

In dynamic method dispatch, what happens if the subclass doesn't have an overridden method for a method in the superclass?

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T11:01:38.097Z  

```cpp
class Shape {
    protected int area;

    public Shape() {
        area = 0;
    }

    public void printArea() {
        System.out.println("Area: " + area);
    }
}

class Rectangle extends Shape {
    private int length;
    private int width;

    public Rectangle(int l, int w) {
        length = l;
        width = w;
        area = length * width;
    }

    @Override
    public void printArea() {
        System.out.println("Rectangle Area: " + area);
    }
}

class Codechef {
    public static void main(String[] args) {
        Shape s;
        Rectangle r = new Rectangle(4, 6);

        s = r;
        s.printArea();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP264)