# CLGOPJP262

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Upcasting Usage

Upcasting is often used in Java in the context of:

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T11:01:15.258Z  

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

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP262)