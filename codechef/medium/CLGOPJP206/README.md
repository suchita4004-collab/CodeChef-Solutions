# CLGOPJP206

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Constructor Call Order

What is the order of constructor calls when you create an ElectricCar object?

```
class Vehicle {
    Vehicle() {
        System.out.println("Vehicle constructor");
    }

    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {
    Car() {
        System.out.println("Car constructor");
    }

    void start() {
        System.out.println("Car started");
    }
}

class ElectricCar extends Car {
    ElectricCar() {
        System.out.println("ElectricCar constructor");
    }

    void start() {
        System.out.println("ElectricCar started");
    }
}

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-04T14:21:57.627Z  

```cpp
// Base class
class Vehicle {
    String make;
    String model;

    Vehicle(String make, String model) {
        this.make = make;
        this.model = model;
    }

    void start() {
        System.out.println("Starting the " + make + " " + model);
    }

    void stop() {
        System.out.println("Stopping the " + make + " " + model);
    }
}

// Derived class Car inheriting from Vehicle
class Car extends Vehicle {
    int numberOfDoors;

    Car(String make, String model, int numberOfDoors) {
        super(make,model);
        this.numberOfDoors = numberOfDoors;
    }

    void honk() {
        System.out.println("Honking the horn of the " + make + " " + model);
    }
}

// Derived class Motorcycle inheriting from Vehicle
class Motorcycle extends Vehicle {
    String engineType;

    Motorcycle(String make, String model, String engineType) {
        super(make,model);
        this.engineType = engineType;
    }

    void wheelie() {
        System.out.println("Performing a wheelie on the " + make + " " + model);
    }
}

class Codechef {
    public static void main(String[] args) {
        // Create an instance of the Car class
        Car myCar = new Car("Toyota", "Camry", 4);
        myCar.start();
        myCar.honk();
        myCar.stop();

        // Create an instance of the Motorcycle class
        Motorcycle myMotorcycle = new Motorcycle("Harley-Davidson", "Sportster", "4-stroke");
        myMotorcycle.start();
        myMotorcycle.wheelie();
        myMotorcycle.stop();
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CLGOPJP206)