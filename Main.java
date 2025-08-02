import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManagementSystem sms = new StudentManagementSystem();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter number: ");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter Roll Number: ");
                    String roll = sc.nextLine().trim();
                    System.out.print("Enter Grade: ");
                    String grade = sc.nextLine().trim();
                    System.out.print("Enter Age: ");
                    int age;
                    while (!sc.hasNextInt()) {
                        System.out.print("Invalid age. Enter a valid integer: ");
                        sc.next();
                    }
                    age = sc.nextInt();
                    sc.nextLine();

                    if (name.isEmpty() || roll.isEmpty() || grade.isEmpty() || age <= 0) {
                        System.out.println("Invalid input. All fields are required.");
                    } else {
                        sms.addStudent(new Student(name, roll, grade, age));
                        System.out.println("Student added successfully!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Roll Number to Remove: ");
                    String rollToRemove = sc.nextLine();
                    if (sms.removeStudent(rollToRemove)) {
                        System.out.println("Student removed successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number to Search: ");
                    String rollToSearch = sc.nextLine();
                    Student found = sms.searchStudent(rollToSearch);
                    if (found != null) {
                        System.out.println("Student Found: " + found);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.println("All Students:");
                    sms.displayAllStudents();
                    break;

                case 5:
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);
    }
}
