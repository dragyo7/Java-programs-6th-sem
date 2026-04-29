import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class StudentFileHandler {

    private static final String FILE_NAME = "student.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        System.out.println("Prac 8 by Abhyudaya Aware 23001094");
        do {
            System.out.println("\n===== Student Record Manager =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addStudent(scanner);
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);

        scanner.close();
    }

    // Method to add a student record to the file (append mode)
    private static void addStudent(Scanner scanner) {
        System.out.print("Enter Roll No: ");
        String rollNo = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Course: ");
        String course = scanner.nextLine();
        System.out.print("Enter Marks: ");
        String marks = scanner.nextLine();

        // Create a formatted record: rollNo,name,course,marks followed by newline
        String record = rollNo + "," + name + "," + course + "," + marks + "\n";

        // Use FileOutputStream in append mode (true = append)
        try (FileOutputStream fos = new FileOutputStream(FILE_NAME, true)) {
            byte[] data = record.getBytes(); // convert string to byte array
            fos.write(data);
            System.out.println("Student record added successfully.");
        } catch (FileNotFoundException e) {
            System.err.println("Error: File not found - " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Error: IO exception occurred - " + e.getMessage());
        }
    }

    // Method to read and display all student records from the file
    private static void displayStudents() {
        try (FileInputStream fis = new FileInputStream(FILE_NAME)) {
            byte[] data = fis.readAllBytes(); // read entire file as bytes
            String content = new String(data); // convert bytes to string

            if (content.isEmpty()) {
                System.out.println("No student records found.");
                return;
            }

            System.out.println("\n===== Student Records =====");
            String[] lines = content.split("\n"); // split into individual records
            for (String line : lines) {
                if (line.trim().isEmpty()) continue;
                String[] fields = line.split(",");
                if (fields.length == 4) {
                    System.out.println("Roll No : " + fields[0]);
                    System.out.println("Name    : " + fields[1]);
                    System.out.println("Course  : " + fields[2]);
                    System.out.println("Marks   : " + fields[3]);
                    System.out.println("-------------------------");
                } else {
                    System.out.println("Malformed record: " + line);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error: student.txt not found. Please add a student first.");
        } catch (IOException e) {
            System.err.println("Error: IO exception while reading file - " + e.getMessage());
        }
    }
}