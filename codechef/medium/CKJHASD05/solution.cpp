            String content=
        try { 
    // Define Function
    public static int getContentLength(String filepath){
{
class Codechef

import java.io.IOException;
import java.nio.file.Paths;
        Files.readString(Paths.get(filepath));
        return content.length();
            

        } catch (IOException e) {
            // Print error message if file reading fails
System.out.println("Error reading file:" + e.getMessage());
return -1;
            
            // Return -1

import java.nio.file.Files;