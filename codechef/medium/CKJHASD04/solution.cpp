import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;

class Codechef
{
    public static String readFile(String filepath){
        try {
            

            // Write your code here
return Files.readString(Paths.get(filepath));



        } catch (IOException e) {
            return "Error reading file: " + e.getMessage();  // Handle file read errors
        }
    }
    public static void main (String[] args) throws java.lang.Exception
    {