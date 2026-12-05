import java.util.Scanner;

class Codechef {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int length, width;

        try {
            if (!scanner.hasNextInt()) {
                throw new
                IllegalArgumentException(
                    "Invalid Argument: Length and width must be integers.");
                    // Complete the if block
            }
             length = scanner.nextInt();

            if (!scanner.hasNextInt()) {
               throw new
               IllegalArgumentException (
                   "Invalid Argument: Length and width must be integers.");// Complete the if block 
            }
             width = scanner.nextInt();

            // Check for negative values
            if (length < 0 || width < 0) {
              throw new
                  IllegalArgumentException(
                      "Invalid Argument: Length and width must be positive values.") ; // Complete the if block
            }

            // Calculate the area of the rectangle
            int area = length * width;

            // Display the result
            System.out.println("Area: " + area);
        } catch (IllegalArgumentException e) {
           System.out.println(e.getMessage()); // Print the error message
        } catch (Exception e) {
            System.out.println("An unknown error occurred.");
        } finally {
            scanner.close();
        }
    }
}
