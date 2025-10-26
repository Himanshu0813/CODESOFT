package java_internship_projects;

import java.util.Scanner;

// Custom Exception class for invalid marks
class InvalidMarksException extends Exception {
    public InvalidMarksException(String message) {
        super(message);
    }
}

// Main StudentGradeCalculator class
public class StudentGradeCalculator {

    // getTotalMarks method to get total marks from user for given number of subjects
    public static double getTotalMarks(Scanner scn, int subjects) throws InvalidMarksException {
        double totalMarks = 0;

        // Loop through each subject to get marks
        for (int i = 1; i <= subjects; i++) {
            System.out.print("Enter Marks for subject " + i + " (out of 100): ");
            try {
                double marks = scn.nextDouble(); // Read marks

                // Check if marks are valid
                if (marks < 0 || marks > 100) {
                    throw new InvalidMarksException("Invalid Marks! Please enter between 0 to 100.");
                }

                totalMarks += marks; // Add valid marks to total

            } catch (InvalidMarksException e) {
                // Handle invalid marks exception
                System.out.println(e.getMessage());
                i--; // Repeat current subject input
            } catch (Exception e) {
                // Handle non-numeric input
                System.out.println("Invalid input! Please enter numeric values only.");
                scn.nextLine(); // Clear invalid input
                i--; // Repeat current subject input
            }
        }

        return totalMarks; // Return total marks
    }

    // calculateGrade method to calculate grade based on average marks
    public static String calculateGrade(double average) {
        if (average > 90) return "A+";
        else if (average >= 80) return "A";
        else if (average >= 70) return "B";
        else if (average >= 60) return "C";
        else if (average >= 50) return "D";
        else return "F";
    }

    // displayResult method to display the final result
    public static void displayResult(int subjects, double totalMarks, double average, String grade) {
        System.out.println("\n--------Result---------");
        System.out.println("Total Marks: " + totalMarks + " / " + (subjects * 100));
        System.out.println("Average Percentage: " + average + "%");
        System.out.println("Grade: " + grade);
    }

    // Main method
    public static void main(String[] args) {

        try {
            Scanner scn = new Scanner(System.in);
            System.out.println("Welcome to the Student Grade Calculator");

            int subjects = 0;

            // Loop until a valid number of subjects is entered
            while (true) {
                System.out.print("Enter total number of subjects(subjects should be less and equal to 6) : ");
                try {
                    subjects = scn.nextInt(); // Read number of subjects

                    // Check if subjects are within valid range
                    if (subjects <= 0) {
                        throw new IllegalArgumentException("Number of subjects must be greater than zero. Please try again.");
                    }
                    if (subjects > 6) {
                        throw new IllegalArgumentException("Number of subjects must be smaller than 6. Please try again.");
                    }
                    break; // Valid input, exit loop

                } catch (IllegalArgumentException e) {
                    // Handle invalid number of subjects
                    System.out.println("Error: " + e.getMessage());
                } catch (Exception e) {
                    // Handle non-integer input
                    System.out.println("Invalid input! Please enter an integer value.");
                    scn.nextLine(); // Clear invalid input
                }
            }

            // Get total marks for all subjects
            double totalMarks = getTotalMarks(scn, subjects);
            double average = totalMarks / subjects; // Calculate average
            String grade = calculateGrade(average); // Calculate grade

            // Display final result
            displayResult(subjects, totalMarks, average, grade);

            System.out.println("\nThank you for using the Student Grade Calculator!");
            scn.close(); // Close scanner

        } catch (InvalidMarksException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected Error: " + e.getMessage());
        }
    }
}
