
            // Step 4: Write the JSON object to the file with pretty print (4 spaces indentation)
            fileWriter.write(product.toString(4));

            // Step 5: Close the writer
            fileWriter.close();

            System.out.println("JSON data saved to file successfully!");

        } catch (Exception e) {
            System.out.println("Error writing to the JSON file.");
            e.printStackTrace();
        }
    }
}
