import java.io.RandomAccessFile;
import java.io.IOException;

class Codechef {

    // Function to read a specific byte from the file
    public static char readByte(String filepath, int position) {
        try {

            RandomAccessFile file = new RandomAccessFile(filepath, "r");

            // Complete line to move the pointer to provided position
  file.seek(position);

            // Read and display the byte at the position
            byte data = file.readByte();
            return (char)data;
            
        } catch (IOException e) {
            return '0';
        }