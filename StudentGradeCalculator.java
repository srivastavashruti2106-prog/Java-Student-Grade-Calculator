import java.util.Scanner;

public class StudentGradeCalculator {

    // Method to calculate grade
    static String calculateGrade(double average) {

        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "Fail";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char again;

        do {

            System.out.println("\n======================================");
            System.out.println("       STUDENT GRADE CALCULATOR");
            System.out.println("======================================");

            System.out.print("\nEnter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter number of subjects: ");
            int subjects = sc.nextInt();

            // Validate number of subjects
            if (subjects <= 0) {
                System.out.println("Invalid number of subjects!");

                sc.nextLine();

                System.out.print("\nDo you want to calculate again? (Y/N): ");
                again = sc.nextLine().charAt(0);
                continue;
            }

            // Array to store marks
            double[] marks = new double[subjects];

            double total = 0;

            // Enter marks
            for (int i = 0; i < subjects; i++) {

                while (true) {

                    System.out.print(
                        "Enter marks for Subject " + (i + 1) + " (0-100): "
                    );

                    double mark = sc.nextDouble();

                    if (mark >= 0 && mark <= 100) {
                        marks[i] = mark;
                        total += mark;
                        break;
                    } else {
                        System.out.println(
                            "Invalid marks! Please enter marks between 0 and 100."
                        );
                    }
                }
            }

            // Calculate average
            double average = total / subjects;

            // Calculate grade
            String grade = calculateGrade(average);

            // Display result
            System.out.println("\n======================================");
            System.out.println("              RESULT");
            System.out.println("======================================");

            System.out.println("Student Name : " + name);
            System.out.printf("Total Marks  : %.2f%n", total);
            System.out.printf("Average      : %.2f%%%n", average);
            System.out.println("Grade        : " + grade);

            System.out.println("======================================");

            // Clear leftover newline
            sc.nextLine();

            System.out.print("\nDo you want to calculate again? (Y/N): ");
            again = sc.nextLine().charAt(0);

        } while (again == 'Y' || again == 'y');

        System.out.println("\nThank you for using Student Grade Calculator!");

        sc.close();
    }
}