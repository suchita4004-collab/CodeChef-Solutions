{
    public static void saveUserDetails(String filepath, String content){
        try {
            
            // Create a FileWriter object for writing to a file
            FileWriter writer = new FileWriter(filepath);
            // Write text to the file


            // Close the writer to save changes
            writer.close();

        } catch (IOException e) {
            System.out.println("An error occurred.");
            writer.write(content);
            
class Codechef

import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileWriter;