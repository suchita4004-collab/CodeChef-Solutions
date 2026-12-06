# AJHSEF04

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Count CSV Rows

You are tasked with reading a CSV file and counting the total number of rows in the file. The CSV file contains multiple rows and columns of data. You will use OpenCSV library to read and process the file. The program should print the total number of rows  **excluding header**.

 **Steps to Follow** 

- Create a FileReader object to read the CSV file using the given filePath.
- Create a CSVReader object by wrapping the FileReader.
- Inside the loop, increment the rowCount variable for each non-null row.
- After the loop, print the total number of rows(excluding header).

 **Expected Output** 

```
Total number of rows: 3

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-06T12:48:30.983Z  

```cpp
            // Step 4: Loop through each row until null (end of file)
            String[] row = csvReader.readNext();

            // Step 3: Read the first row of the CSV file and store it in a String array
            CSVReader csvReader = new CSVReader(fileReader);


            // Step 2: Wrap FileReader with CSVReader from OpenCSV
            // Step 1: Create a FileReader to read the CSV file
            FileReader fileReader = new FileReader(filePath);
        try {

        int rowCount = 0;  // Variable to count rows

    public static void main(String[] args) {
    public static String filePath = "/home/chef/workspace/products.csv";
    // Static file path to the CSV file you want to read (change as needed)
public class Codechef {

import java.io.FileReader;
import com.opencsv.CSVReader;
```

---

[View on CodeChef](https://www.codechef.com/problems/AJHSEF04)