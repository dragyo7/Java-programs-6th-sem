import java.io.*;
import java.util.*;

public class SmartExceptionDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();

        try {
            System.out.print("Enter file path: ");
            String path = sc.nextLine();

            File file = new File(path);
            Scanner fileReader = new Scanner(file);

            // Extract integers from any type of file
            while (fileReader.hasNext()) {
                String token = fileReader.next();

                try {
                    int num = Integer.parseInt(token.replaceAll("[^0-9-]", ""));
                    numbers.add(num);
                } catch (NumberFormatException e) {
                    // ignore non-numeric tokens
                }
            }

            fileReader.close();

            if(numbers.isEmpty()){
                System.out.println("No integers found in file.");
                return;
            }

            System.out.println("Abhyudaya Aware 23001094");
            System.out.println("Numbers extracted from file: " + numbers);

        } catch (IOException e) {
            System.out.println("Error: File cannot be found or read.");
            return;
        }

        try {
            System.out.print("Enter an integer to search nearest value: ");
            int target = sc.nextInt();

            int nearestIndex = 0;
            int minDiff = Math.abs(numbers.get(0) - target);

            for(int i = 1; i < numbers.size(); i++) {
                int diff = Math.abs(numbers.get(i) - target);
                if(diff < minDiff) {
                    minDiff = diff;
                    nearestIndex = i;
                }
            }

            System.out.println("Nearest number: " + numbers.get(nearestIndex));
            System.out.println("Index of nearest number: " + nearestIndex);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index accessed.");
        }

        System.out.println("Program completed safely.");
    }
}
//C:\Users\ABHYUDAYA\OneDrive\Desktop\prac7.txt