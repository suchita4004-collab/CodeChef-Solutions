# CKJHASD12

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Save User Details

In this task, you need to write content to a file using Java. The file `userDetails.txt` should be  **created or overwritten**  with the given content.

 **File Path:** 
You can use either of the below paths:

- /home/chef/workspace/userDetails.txt
- userDetails.txt

 **Steps to Follow** 

- Define a method saveUserDetails It should take two parameters: the file path and the content to write.
- Create a FileWriter object Use FileWriter writer = new FileWriter(filepath); This will create the file if it doesn’t exist or overwrite it if it does.
- Write to the file Use writer.write(content); to write the given string to the file.
- Close the writer Always call writer.close(); to ensure the content is saved properly and resources are freed.
- Handle exceptions Wrap the file writing code in a try-catch block. If any IOException occurs, print: An error occurred.

 **Don't forget to see the changes as you run the code**

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T06:35:15.656Z  

```cpp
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
```

---

[View on CodeChef](https://www.codechef.com/problems/CKJHASD12)