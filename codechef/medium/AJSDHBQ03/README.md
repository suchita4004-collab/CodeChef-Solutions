# AJSDHBQ03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Updating Data in the Middle of a File

In this task, you need to read a specific byte from a file using Java. The file `read.txt` should already exist at the specified location.

 **File Path:** 
You can use either of the below paths:

- /home/chef/workspace/read.txt
- read.txt

 **Steps to Follow:** 

- The readByte function should reference the given file path.
- Use Java’s RandomAccessFile to open the file in read mode.
- Move the file pointer to the specified byte position using seek(position).
- Read the byte at the given position and return it as a character.
- Handle exceptions properly to ensure a default value is returned in case of file access issues.
- If an error occurs while reading the file, return the character '0'.

 **Expected Output** 

```
d

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T10:42:58.982Z  

```cpp
import java.io.RandomAccessFile;
import java.io.IOException;

class Codechef {

    // Function to read a specific byte from the file
    public static char readByte(String filepath, int position) {
        try {

            RandomAccessFile file = new RandomAccessFile(filepath, "r");

            // Complete line to move the pointer to provided position
  file.seek(position);

            // Read and display the byte at the position
            byte data = file.readByte();
            return (char)data;
            
        } catch (IOException e) {
            return '0';
        }
```

---

[View on CodeChef](https://www.codechef.com/problems/AJSDHBQ03)