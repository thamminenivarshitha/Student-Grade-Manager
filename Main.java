import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Read number safely
    static int readNumber(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        System.out.println("===== STUDENT GRADE MANAGER =====");

        int n;

        do {
            n = readNumber("Enter number of students: ");
        } while (n <= 0);

        // Get student details
        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter name: ");
            String name = sc.nextLine().trim();

            while (name.isEmpty()) {
                System.out.print("Enter a valid name: ");
                name = sc.nextLine().trim();
            }

            int roll;

            while (true) {
                roll = readNumber("Enter roll number: ");

                boolean duplicate = false;

                for (Student s : students) {
                    if (s.getRollNumber() == roll) {
                        duplicate = true;
                        break;
                    }
                }

                if (!duplicate) {
                    break;
                }

                System.out.println("Duplicate roll number!");
            }

            int[] marks = new int[5];

            for (int j = 0; j < 5; j++) {

                while (true) {
                    marks[j] = readNumber(
                        "Enter subject " + (j + 1) + " marks: "
                    );

                    if (marks[j] >= 0 && marks[j] <= 100) {
                        break;
                    }

                    System.out.println("Marks must be 0 to 100!");
                }
            }

            students.add(new Student(name, roll, marks));
        }

        // Display report
        System.out.println("\n========== STUDENT REPORT ==========");

        System.out.printf("%-15s %-10s %-10s %-12s %-8s%n",
                "Name", "Roll No", "Total", "Percentage", "Grade");

        for (Student s : students) {
            System.out.printf("%-15s %-10d %-10d %-12.2f %-8s%n",
                    s.getName(),
                    s.getRollNumber(),
                    s.calculateTotal(),
                    s.calculatePercentage(),
                    s.calculateGrade());
        }

        // Find topper
        Student topper = students.get(0);

        for (Student s : students) {
            if (s.calculateTotal() > topper.calculateTotal()) {
                topper = s;
            }
        }

        System.out.println("\nCLASS TOPPER: " + topper.getName());

        // Search student
        int search = readNumber("\nEnter roll number to search: ");

        boolean found = false;

        for (Student s : students) {
            if (s.getRollNumber() == search) {
                System.out.println("Student Found!");
                System.out.println("Name: " + s.getName());
                System.out.println("Total: " + s.calculateTotal());
                System.out.println("Percentage: " +
                        s.calculatePercentage());
                System.out.println("Grade: " + s.calculateGrade());

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }

        sc.close();
    }
}