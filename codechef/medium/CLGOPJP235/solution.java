import java.util.Scanner;

class Vehicle {
    public String model;
    public int rentalRate;

    public Vehicle(String model, int rentalRate) {
        this.model = model;
        this.rentalRate = rentalRate;
    }

    public int calculateRentalCost(int days) {
        // Default calculation based on rental rate
        return days * rentalRate;
    }
}

class Car extends Vehicle {
    public int seats;

    public Car(String model, int rentalRate, int seats) {
        super(model, rentalRate);
        this.seats = seats;
    }

    @Override
    public int calculateRentalCost(int days) {
        // Override the method to calculate cost based on seats, days, and rental rate
        return seats * days * rentalRate;
    }
}

class Codechef {
    public static void main(String[] args) {
        // Write the code here
        Scanner sc = new Scanner(System.in);
        
        String model=sc.next();
        int rentalRate=sc.nextInt();
        int seat =sc.nextInt();
        int days =sc.nextInt();
        Car car =new Car(model,rentalRate,seat);
        System.out.println(car.calculateRentalCost(days));
        sc.close();
    }
}
