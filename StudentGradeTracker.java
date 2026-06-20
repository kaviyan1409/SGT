import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentGradeTracker {
    private static class Student {
        String name;
        double grade;

        Student(String name, double grade) {
            this.name = name;
            this.grade = grade;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.println("=== Student Grade Tracker ===");
        System.out.print("Enter number of students: ");
        int count = 0;
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                count = Integer.parseInt(line);
                if (count <= 0) {
                    System.out.print("Please enter a positive integer: ");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.print("Invalid number, please try again: ");
            }
        }

        for (int i = 0; i < count; i++) {
            System.out.printf("\nStudent %d name: ", i + 1);
            String name = scanner.nextLine().trim();
            double grade = 0;
            while (true) {
                System.out.printf("Student %d grade (0-100): ", i + 1);
                String gradeStr = scanner.nextLine().trim();
                try {
                    grade = Double.parseDouble(gradeStr);
                    if (grade < 0 || grade > 100) {
                        System.out.println("Grade must be between 0 and 100.");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid grade, please enter a number.");
                }
            }
            students.add(new Student(name, grade));
        }

        if (students.isEmpty()) {
            System.out.println("No student data entered.");
            return;
        }

        double sum = 0;
        double max = Double.NEGATIVE_INFINITY;
        double min = Double.POSITIVE_INFINITY;
        String topStudent = "";
        String bottomStudent = "";

        for (Student s : students) {
            sum += s.grade;
            if (s.grade > max) {
                max = s.grade;
                topStudent = s.name;
            }
            if (s.grade < min) {
                min = s.grade;
                bottomStudent = s.name;
            }
        }

        double average = sum / students.size();
        System.out.println("\n=== Results ===");
        System.out.printf("Average grade: %.2f\n", average);
        System.out.printf("Highest grade: %.2f (Student: %s)\n", max, topStudent);
        System.out.printf("Lowest grade: %.2f (Student: %s)\n", min, bottomStudent);
    }
}
