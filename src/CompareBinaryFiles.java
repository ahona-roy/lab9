import java.io.*;

public class CompareBinaryFiles {
    public static void main(String[] args) {

        String file1 = "file1.bin";
        String file2 = "file2.bin";

        try {
            FileInputStream fis1 = new FileInputStream(file1);
            FileInputStream fis2 = new FileInputStream(file2);

            int byte1, byte2;
            int position = 1;
            boolean areEqual = true;

            while (true) {
                byte1 = fis1.read();
                byte2 = fis2.read();

                if (byte1 != byte2) {
                    System.out.println("Two files are not equal: byte position at which two files differ is " + position);
                    areEqual = false;
                    break;
                }

                if (byte1 == -1)  // End of both files
                    break;

                position++;
            }

            if (areEqual) {
                System.out.println("Two files are equal");
            }

            fis1.close();
            fis2.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
