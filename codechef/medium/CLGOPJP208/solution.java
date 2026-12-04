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
