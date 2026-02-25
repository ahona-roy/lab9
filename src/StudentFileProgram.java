import java.io.*;
import java.util.Scanner;

public class StudentFileProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Accept student details
            System.out.println("Enter student details - Rollno, Name, Subject, Marks:");
            int rollNo = sc.nextInt();
            sc.nextLine();  // consume newline
            String name = sc.nextLine();
            String subject = sc.nextLine();
            double marks = sc.nextDouble();

            // Enter file name
            System.out.println("Enter the name of existing file:");
            String fileName = sc.next();

            // Write to file
            FileWriter fw = new FileWriter(fileName, true);
            fw.write("Roll No: " + rollNo + "\n");
            fw.write("Name: " + name + "\n");
            fw.write("Subject: " + subject + "\n");
            fw.write("Marks: " + marks + "\n");
            fw.write("-------------------------\n");
            fw.close();

            System.out.println("\nContent of the file:\n");

            // Read from file
            FileReader fr = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}