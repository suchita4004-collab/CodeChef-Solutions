import java.util.Scanner;

class Employee {
    protected String name;

    Employee(String name) {
        this.name = name;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
    }
}

class Worker extends Employee {
    private int hourlyRate;

    Worker(String name, int hourlyRate) {
        super(name);
        this.hourlyRate = hourlyRate;
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // Call the base class method
        System.out.println("Hourly Rate: $" + hourlyRate);
    }
}

class Codechef {
    public static void main(String[] args) {
        // Write your code here
        Scanner sc =new Scanner(System.in);
        String name =sc.next();
        int hourlyRate =sc.nextInt();
        
        
        Employee employee =new Worker(name,hourlyRate);
        employee.displayInfo();
        
        sc.close();
        
        
    }
}
