import java.io.*;
import java.util.*;

public class Main {
    public static void generateFibonacci(int n, PrintWriter out) {
        int first = 0, second = 1, next;

        if (n <= 0) return;

        out.print(first);
        if (n > 1) out.print(" " + second);

        for (int i = 3; i <= n; i++) {
            next = first + second;
            out.print(" " + next);
            first = second;
            second = next;
        }
        out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        generateFibonacci(n, new PrintWriter(System.out, true));
    }
}