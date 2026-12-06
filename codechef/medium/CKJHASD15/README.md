# CKJHASD15

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Worked Example - Append Lines to a File

In this example, we have appended two lines of text to an existing file using Java’s `FileWriter`. The file `output.txt` is updated with the new content.

 **File Path:** 
You can use either of the below paths:

- /home/chef/workspace/output.txt
- output.txt

 **Don't forget to see the changes as you run the code**

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T10:22:50.049Z  

```cpp
            writer.write(lineOne + "\n");
            writer.write(lineTwo + "\n");

            // Close the writer to save changes
            writer.close();
        } catch (IOException e) {
            System.out.println("An error occurred");
        }
    }
    
    public static void main (String[] args) throws java.lang.Exception {
        String filepath = "/home/chef/workspace/output.txt";
        String lineOne = "Line 1";
        String lineTwo = "Line 2";
        addLinesToFile(filepath, lineOne, lineTwo);
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/CKJHASD15)