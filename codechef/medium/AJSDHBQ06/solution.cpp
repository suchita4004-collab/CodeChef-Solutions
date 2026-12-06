
    public static void main(String[] args) {
        String filepath1 = "/home/chef/workspace/Existence.txt"; 
        String filepath2 = "/home/chef/workspace/temp.txt"; 

        // Call the function to check file existence
        if (doesFileExist(filepath1)) {
            System.out.println("The file '" + filepath1 + "' exists.");
        } else {
            System.out.println("The file '" + filepath1 + "' does not exist.");
        }

        // Call the function to check file existence
        if (doesFileExist(filepath2)) {
            System.out.println("The file '" + filepath2 + "' exists.");
        } else {
            System.out.println("The file '" + filepath2 + "' does not exist.");
        }
    }
}
