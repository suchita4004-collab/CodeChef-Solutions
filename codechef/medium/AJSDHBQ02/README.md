# AJSDHBQ02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Reading a Specific Byte

In this example, we read a specific byte from a text file and print it to the console. The file `byte.txt` is already saved at the specified location.

 **File Path** :
You can use either of the below paths:

- /home/chef/workspace/read.txt
- read.txt

Observe the function implementation, and click the "Submit" button to run the tests.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T10:40:30.910Z  

```cpp
        System.out.println(readSpecificByte(filepath, position));
        // Call the function to read the specific byte

        int position = 9;               // Position of the byte to read (1-based indexing)
        String filepath = "/home/chef/workspace/read.txt"; // Ensure the file exists
    public static void main(String[] args) {

    }
        }
            return '0';
        } catch (IOException e) {
            
            return (char)data;  // data is in integer/number form, so here we are converting it to character
            file.seek(position); 

            // Read and display the byte at the position
            byte data = file.readByte();
            RandomAccessFile file = new RandomAccessFile(filepath, "r");
            // Directly move to the specified position
        try {

    public static char readSpecificByte(String filepath, int position) {
```

---

[View on CodeChef](https://www.codechef.com/problems/AJSDHBQ02)