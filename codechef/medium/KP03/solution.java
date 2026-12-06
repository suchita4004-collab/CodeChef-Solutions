import java.util.*;
import java.lang.*;
import java.io.*;

// Interface A definition
interface A {
    void display();
    void print_pattern(int n);
}

// MyClass implementing interface A
class MyClass implements A {
    private String name;
    private int age;

    // Constructor to initialize variables
    public MyClass(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Implementing the display method
    @Override
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // Implementing the print_pattern method
    @Override
    public void print_pattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        
        // Reading inputs
        if(sc.hasNextLine()) {
            String name = sc.nextLine();
            int age = sc.nextInt();
            int n = sc.nextInt();
            
            // Creating object and calling interface methods
            MyClass obj = new MyClass(name, age);
            obj.display();
            obj.print_pattern(n);
        }
        
        sc.close();
    }
}