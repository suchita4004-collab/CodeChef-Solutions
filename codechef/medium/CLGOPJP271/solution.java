class Codechef {
    // static Method declaration with 'throws' keyword
    public static int convertStringToInt(String str) throws NumberFormatException {
        return Integer.parseInt(str);
    }

    public static void main(String[] args) {
        String nonNumericString = "abc";

        try {
            int result = convertStringToInt(nonNumericString);
            System.out.println("Converted value: " + result);
        } catch (NumberFormatException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
