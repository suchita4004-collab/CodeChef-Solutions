        String newData = "UPDATED";      // Data to be written
        String filepath = "/home/chef/workspace/middle.txt"; // Ensure the file exists
    public static void main(String[] args) {

    }
        }
            System.err.println("Error: " + e.getMessage());
        } catch (IOException e) {

            
            // Overwrite the data starting at the specified position


            // Move to the specific position
            // Write code here

           
            System.out.println("Updated the file starting at position" + position + " with data: " + newData);
import java.io.RandomAccessFile;
import java.io.IOException;

class Codechef {
    // Function to update file data at a specific position
    public static void updateFileData(String filepath, String newData, int position) {
        try 
           (RandomAccessFile file = new RandomAccessFile(filepath, "rw")) {
            
            
            file.seek(position);
            file.writeBytes(newData);

        int position = 10;               // Position to start writing (0-based indexing)
