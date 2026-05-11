import java.util.Scanner;

public class Main {

    static final int MAX_STUDENTS = 100;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student[] students = new Student[MAX_STUDENTS];
        int index = 0;
        int choice;

        do {
            System.out.println("\n");
            System.out.println("╔════════════════════════════════════╗");
            System.out.println("║   STUDENT MANAGEMENT SYSTEM       ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.println("1. ➕ Add Student");
            System.out.println("2. 📋 Display All Students");
            System.out.println("3. 🔍 Search Student by ID");
            System.out.println("4. 🏆 Show Topper (Highest Marks)");
            System.out.println("5. 🚪 Exit Program");
            System.out.println("────────────────────────────────────");
            System.out.print("Enter your choice (1-5): ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();

                    if (index >= MAX_STUDENTS) {
                        System.out.println("❌ Cannot add more students. Maximum limit reached!");
                        break;
                    }

                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter marks (0-100): ");
                    float marks = sc.nextFloat();

                    if (marks < 0 || marks > 100) {
                        System.out.println("❌ Invalid marks! Please enter marks between 0-100.");
                        break;
                    }

                    students[index] = new Student(name, marks);
                    index++;

                    System.out.println("✅ Student added successfully!");
                    System.out.println("Student ID: " + students[index - 1].getId());
                    break;

                case 2:
                    if (index == 0) {
                        System.out.println("❌ No students found. Add students first!");
                    } else {
                        System.out.println("\n📋 DISPLAYING ALL STUDENTS:\n");

                        for (int i = 0; i < index; i++) {
                            students[i].display();
                        }

                        System.out.println("Total Students: " + index);
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < index; i++) {
                        if (students[i].getId() == searchId) {
                            System.out.println("\n✅ STUDENT FOUND:\n");
                            students[i].display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("❌ Student with ID " + searchId + " not found!");
                    }
                    break;

                case 4:
                    if (index == 0) {
                        System.out.println("❌ No students available!");
                    } else {
                        Student topper = students[0];

                        for (int i = 1; i < index; i++) {
                            if (students[i].getMarks() > topper.getMarks()) {
                                topper = students[i];
                            }
                        }

                        System.out.println("\n🏆 TOPPER DETAILS (Highest Marks):\n");
                        topper.display();
                    }
                    break;

                case 5:
                    System.out.println("\n👋 Thank you for using Student Management System!");
                    System.out.println("Program exited successfully.");
                    break;

                default:
                    System.out.println("❌ Invalid choice! Please enter a number between 1-5.");
                    continue;
            }

        } while (choice != 5);

        sc.close();
    }
}