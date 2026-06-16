import java.util.Scanner;

public class SecureQuizGrader {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numStudents = 0;

        while (true) {
            System.out.print("Enter the number of students: ");
            String input = sc.nextLine().trim();
            try {
                numStudents = Integer.parseInt(input);
                if (numStudents > 0) {
                    break;
                } else {
                    System.out.println("Number must be greater than zero.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a whole number.");
            }
        }

        for (int i = 1; i <= numStudents; i++) {
            System.out.println("\n--- Entering scores for Student " + i + " ---");

            double total = 0.0;
            int count = 0;

            while (true) {
                System.out.print("Enter a quiz score (0–100) or -1 to finish: ");
                String entry = sc.nextLine().trim();

                try {
                    int score = Integer.parseInt(entry);

                    if (score == -1) {
                        // Sentinel value: end input for this student
                        break;
                    }

                    if (score < 0 || score > 100) {
                        System.out.println("Score must be between 0 and 100.");
                        continue;
                    }

                    total += score;
                    count++;

                } catch (NumberFormatException e) {
                    // Handle non-numeric input
                    System.out.println("Invalid input! Please enter a whole number.");
                }
            }

            if (count > 0) {
                double average = total / count;
                System.out.printf("Student %d average score: %.2f%n", i, average);
            } else {
                System.out.printf("No valid scores entered for Student %d.%n", i);
            }
        }

        System.out.println("\nAll student data entry completed.");
        sc.close();
    }
}
