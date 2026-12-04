import java.util.Scanner;

class Product {
    String name;
    int price;

    Product(String name, int price) {
        this.name = name;
        this.price = price;
    }


void display() {
    System.out.println("Product: "+ name +",Price: "+price);
   }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String firstName = sc.nextLine();
        int firstPrice = sc.nextInt();
        sc.nextLine();

        String secondName = sc.nextLine();
        int secondPrice = sc.nextInt();
        Product product = new Product(firstName,firstPrice);

        System.out.println("Product: " + product.name + ", Price: " + product.price);

        product = new Product(secondName,secondPrice);

        System.out.println("Product: "+ product.name + ", Price: " + product.price);

        System.gc();

        System.out.println("Garbage Collection requested");

        sc.close();
    }
}