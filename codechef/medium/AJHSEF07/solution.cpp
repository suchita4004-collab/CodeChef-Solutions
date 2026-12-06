
            csvWriter.writeNext(row1);
            csvWriter.writeNext(row2);
            csvWriter.writeNext(row3);

            // Step 5: Close the CSVWriter to save and free resources
            csvWriter.close();

        } catch (Exception e) {
            // Step 6: Handle exceptions such as file write error
            System.out.println("Error writing CSV file");
            e.printStackTrace();
        }
    }
}
