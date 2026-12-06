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
