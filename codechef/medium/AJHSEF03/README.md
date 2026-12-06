# AJHSEF03

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Reading User Login Details from a CSV File

You are given a partial Java program that reads and prints the content of a CSV file named users.csv. The code uses the OpenCSV library to read each row from the file and print its content along with the row number.

Your task is to complete the missing parts of the code where indicated by // Write your code here.

 **File Path:** 
You can use any of the below file path as a reference:

- users.csv
- /home/chef/workspace/users.csv

 **You can see the content of users.csv file** 

 **Steps to Follow:** 

Step 1: Create a `FileReader` object for the given file path

```
FileReader fileReader = new FileReader(filePath);

```

Step 2: Pass the `fileReader` to `CSVReader`

```
CSVReader csvReader = new CSVReader(fileReader);

```

Step 3: Read the first row from the file into a `String[]` array

```
String[] row = csvReader.readNext();

```

Step 6: Inside the loop, read the next row again

```
row = csvReader.readNext();

```

 **Output** 

```
Row 0: Name Age Email 
Row 1: John 30 john@example.com 
Row 2: Jane 25 jane@example.com 

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T12:47:58.929Z  

```cpp
                // Step 6: Read the next row
                row = csvReader.readNext();
                rowNum++;
            }

            // Step 7: Close the CSVReader to free resources
            csvReader.close();

        } catch (Exception e) {
            // Step 8: Handle exceptions such as file not found or read error
            System.out.println("Error reading CSV file");
            e.printStackTrace();
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/AJHSEF03)