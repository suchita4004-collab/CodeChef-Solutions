# CKJHASD08

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Read Cities File

In this task, you need to read the content of a file and print it line by line using Java. The file `cities.txt` is already saved at the specified location.

 **File Path:** 
You can use either of the below paths:

- /home/chef/workspace/cities.txt
- cities.txt

 **Tasks:** 

- Inside the try block of readFile() method, complete the line.
- Print Each Line Using a Traditional For Loop.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-05T20:03:20.544Z  

```cpp
        } catch (IOException e) {
            // Handling file-related exceptions
            }

            System.out.println("Error reading file: " + e.getMessage());
        }
    }
               System.out.println(lines.get(i)); // Complete this line to print each line
            for (int i = 0; i < lines.size(); i++) {
            // Print each line using a traditional for loop

            ArrayList<String> lines = new ArrayList<>( Files.readAllLines(Paths.get(filePath)) );
            // Read all lines from the file into an ArrayList
        try {
    public static void readFile(String filePath) {
    // Method to read and print the contents of a file
    
public class Codechef {

    // Main method: Entry point of the program
    public static void main(String[] args) {
// Class definition
```

---

[View on CodeChef](https://www.codechef.com/problems/CKJHASD08)