import java.util.*;
import java.lang.*;
import java.io.*;

// Thread 1: Extending the Thread class
class SquareThread extends Thread {
    private int x;

    public SquareThread(int x) {
        this.x = x;
    }

    @Override
    public void run() {
        int result = x * x;
        System.out.println("Square of " + x + " is: " + result);
    }
}

// Thread 2: Implementing the Runnable interface
class CubeThread implements Runnable {
    private int y;

    public CubeThread(int y) {
        this.y = y;
    }

    @Override
    public void run() {
        int result = y * y * y;
        System.out.println("Cube of " + y + " is: " + result);
    }
}

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int x = sc.nextInt();
            int p1 = sc.nextInt();
            int y = sc.nextInt();
            int p2 = sc.nextInt();
            
            SquareThread t1 = new SquareThread(x);
            Thread t2 = new Thread(new CubeThread(y));
            
            // Set priorities
            t1.setPriority(p1);
            t2.setPriority(p2);
            
            // Display priorities
            System.out.println("Thread 1 (Square) Priority: " + t1.getPriority());
            System.out.println("Thread 2 (Cube) Priority: " + t2.getPriority());
            
            try {
                // Check which thread has higher priority and execute it first
                if (t1.getPriority() >= t2.getPriority()) {
                    t1.start();
                    t1.join();
                    
                    t2.start();
                    t2.join();
                } else {
                    t2.start();
                    t2.join();
                    
                    t1.start();
                    t1.join();
                }
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted: " + e.getMessage());
            }
        }
        
        sc.close();
    }
}