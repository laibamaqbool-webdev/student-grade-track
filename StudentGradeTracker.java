import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * CodeAlpha Java Programming Internship
 * TASK 1: Student Grade Tracker
 *
 * Features:
 *  - Input and manage student grades
 *  - Calculate average, highest, and lowest scores (per student & overall)
 *  - Uses ArrayList to store and manage data
 *  - Displays a summary report of all students
 *  - Console-based interface with a simple menu
 */
public class StudentGradeTracker {

    // Represents a single student and their grades
    static class Student {
        private String name;
        private List<Double> grades;

        public Student(String name) {
            this.name = name;
            this.grades = new ArrayList<>();
        }

        public void addGrade(double grade) {
            grades.add(grade);
        }

        public String getName() {
            return name;
        }

        public List<Double> getGrades() {
            return grades;
        }

        public double getAverage() {
            if (grades.isEmpty()) return 0;
            double sum = 0;
            for (double g : grades) sum += g;
            return sum / grades.size();
        }

        public double getHighest() {
            if (grades.isEmpty()) return 0;
            double max = grades.get(0);
            for (double g : grades) if (g > max) max = g;
            return max;
        }

        public double getLowest() {
            if (grades.isEmpty()) return 0;
            double min = grades.get(0);
            for (double g : grades) if (g < min) min = g;
            return min;
        }
    }

    private static List<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addGradesToStudent();
                    break;
                case 3:
                    viewStudentReport();
                    break;
                case 4:
                    viewSummaryReport();
                    break;
                case 5:
                    System.out.println("\nThank you for using Student Grade Tracker. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.\n");
            }
        } while (choice != 5);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=======================================");
        System.out.println("     STUDENT GRADE TRACKER (CodeAlpha)");
        System.out.println("=======================================");
        System.out.println("1. Add New Student");
        System.out.println("2. Add Grades to a Student");
        System.out.println("3. View Individual Student Report");
        System.out.println("4. View Summary Report (All Students)");
        System.out.println("5. Exit");
    }

    private static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Student name cannot be empty!\n");
            return;
        }

        students.add(new Student(name));
        System.out.println("Student \"" + name + "\" added successfully!\n");
    }

    private static void addGradesToStudent() {
        if (students.isEmpty()) {
            System.out.println("No students available. Please add a student first.\n");
            return;
        }

        Student student = selectStudent();
        if (student == null) return;

        System.out.print("How many grades do you want to add? ");
        int count = readInt("");

        for (int i = 1; i <= count; i++) {
            double grade = readDouble("Enter grade #" + i + " (0-100): ");
            student.addGrade(grade);
        }

        System.out.println("Grades added successfully for " + student.getName() + "!\n");
    }

    private static void viewStudentReport() {
        if (students.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }

        Student student = selectStudent();
        if (student == null) return;

        System.out.println("\n---------------------------------------");
        System.out.println("Report for: " + student.getName());
        System.out.println("---------------------------------------");
        System.out.println("Grades: " + student.getGrades());
        System.out.printf("Average: %.2f%n", student.getAverage());
        System.out.printf("Highest: %.2f%n", student.getHighest());
        System.out.printf("Lowest : %.2f%n", student.getLowest());
        System.out.println("---------------------------------------\n");
    }

    private static void viewSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }

        System.out.println("\n=========================================================");
        System.out.println("                 CLASS SUMMARY REPORT");
        System.out.println("=========================================================");
        System.out.printf("%-15s %-10s %-10s %-10s %-10s%n", "Name", "Grades#", "Average", "Highest", "Lowest");
        System.out.println("---------------------------------------------------------");

        double classSum = 0;
        int classCount = 0;
        double classHighest = Double.MIN_VALUE;
        double classLowest = Double.MAX_VALUE;

        for (Student s : students) {
            System.out.printf("%-15s %-10d %-10.2f %-10.2f %-10.2f%n",
                    s.getName(), s.getGrades().size(), s.getAverage(), s.getHighest(), s.getLowest());

            for (double g : s.getGrades()) {
                classSum += g;
                classCount++;
                if (g > classHighest) classHighest = g;
                if (g < classLowest) classLowest = g;
            }
        }

        System.out.println("=========================================================");
        if (classCount > 0) {
            System.out.printf("Overall Class Average: %.2f%n", classSum / classCount);
            System.out.printf("Overall Highest Score: %.2f%n", classHighest);
            System.out.printf("Overall Lowest Score : %.2f%n", classLowest);
        } else {
            System.out.println("No grades entered yet.");
        }
        System.out.println("=========================================================\n");
    }

    private static Student selectStudent() {
        System.out.println("\nSelect a student:");
        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i).getName());
        }
        int index = readInt("Enter number: ") - 1;

        if (index < 0 || index >= students.size()) {
            System.out.println("Invalid selection!\n");
            return null;
        }
        return students.get(index);
    }

    // ---------- Input helper methods (safe reading) ----------

    private static int readInt(String prompt) {
        if (!prompt.isEmpty()) System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid whole number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        return value;
    }
}
