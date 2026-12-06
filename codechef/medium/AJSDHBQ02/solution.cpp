        System.out.println(readSpecificByte(filepath, position));
        // Call the function to read the specific byte

        int position = 9;               // Position of the byte to read (1-based indexing)
        String filepath = "/home/chef/workspace/read.txt"; // Ensure the file exists
    public static void main(String[] args) {

    }
        }
            return '0';
        } catch (IOException e) {
            
            return (char)data;  // data is in integer/number form, so here we are converting it to character
            file.seek(position); 

            // Read and display the byte at the position
            byte data = file.readByte();
            RandomAccessFile file = new RandomAccessFile(filepath, "r");
            // Directly move to the specified position
        try {

    public static char readSpecificByte(String filepath, int position) {