                    String[] parts = line.split(":");
                    // Split into key and value

                               .replace("\"", "");
                               .replace(",", "")
                               .replace("}", "")
                    line = line.replace("{", "")

                if (line.contains(":")) {
                    // Clean unwanted characters
                line = line.trim(); // Remove leading/trailing spaces
            while ((line = br.readLine()) != null) {

            String line;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
    public static void getJsonField(String filePath) {
    // Function to print key-value pairs from a JSON file

class Codechef {

import java.io.*;