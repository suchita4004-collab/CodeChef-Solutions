# CKJHASD17

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Daily Gratitude Logger

In this task, you need to append a given string to a text file in both uppercase and lowercase formats. The file output.txt is already saved at the specified path

 **Steps to Follow:** 

- Open the file in append mode: Use FileWriter with the true flag to enable appending.
- Write the string in both uppercase and lowercase: Convert the string to uppercase and write it to the file. Move to a new line using write("\n"). Convert the string to lowercase and write it to the file.
- Handle exceptions: If an error occurs while writing to the file, print "An error occurred."

 **Expected Content of `output.txt`** 

```
THIS IS A SAMPLE LINE.
this is a sample line.

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T10:40:03.545Z  

```cpp

            // Convert string to lowercase and write it to the file


            // Create a FileWriter in append mode
            

            // Convert string to uppercase and write it to the file
            writer.write("\n");
            writer.close();
            writer.write(line.toLowerCase());
            writer.write("\n");
            writer.write(line.toUpperCase());
            FileWriter writer = new FileWriter(filepath,true);
{
    public static void addFormattedLinesToFile(String filepath, String line) {
        try {
import java.io.IOException;

class Codechef
import java.io.FileWriter;
```

---

[View on CodeChef](https://www.codechef.com/problems/CKJHASD17)