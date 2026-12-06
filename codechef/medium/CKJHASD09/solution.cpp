            int maxLength =0;
            for(int i =0;i<lines.size(); i++)
            {
                if(lines.get(i).length() > maxLength){
                    maxLength=lines.get(i).length();
                }
            }
           
        return maxLength;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.io.IOException;

// Class definition
public class Codechef {
    
    // Method to find length of longest comment
    public static int findLongestComment(String filePath) {
        try {
            List<String> lines =Files.readAllLines(Paths.get(filePath));