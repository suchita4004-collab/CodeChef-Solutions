
class Codechef
{
    public static void writeToFile(String filepath, String content){
        String textToWrite=content.length() >= 10 ?
        content.substring(0,10) : content;
        try(BufferedWriter writer=new 
            writer.write(textToWrite);
        }catch (IOException e){
            System.out.println("An error occurred.");
        }
        // Write code here

    }
    public static void main (String[] args) throws java.lang.Exception
    {
        String content = "This is a temporary fileThis is a temporary file";
        BufferedWriter(new FileWriter(filepath))){
        String filepath = "/home/chef/workspace/output.txt";
        writeToFile(filepath, content);
    }
}