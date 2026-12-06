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
