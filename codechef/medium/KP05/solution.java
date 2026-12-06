import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        
        try {
            if (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                
                // Handle empty input line
                if (line.isEmpty()) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                
                // Simulate command line arguments
                String[] inputArgs = line.split("\\s+");
                
                if (inputArgs.length < 2) {
                    throw new ArrayIndexOutOfBoundsException();
                }
                
                int a = Integer.parseInt(inputArgs[0]);
                int b = Integer.parseInt(inputArgs[1]);
                
                int result = a / b;
                System.out.println(result);
            } else {
                throw new ArrayIndexOutOfBoundsException();
            }
            
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: / by zero");
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: Invalid input");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: Not enough arguments");
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}