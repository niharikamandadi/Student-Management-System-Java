import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n--- Student Management System ---");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Search Student");
                System.out.println("4. Update Student");
                System.out.println("5. Delete Student");
                System.out.println("6. Exit");

                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    if (age <= 0) {
                        System.out.println("Age must be positive");
                        break;   // exits case 1 and goes back to menu
                    }

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    manager.addStudent(new Student(0, name, age, branch));
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    manager.searchStudent(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter ID to update: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    String n = sc.nextLine();

                    System.out.print("New Age: ");
                    int a = sc.nextInt();
                    sc.nextLine();

                    if (a <= 0) {
                        System.out.println("Age must be positive");
                        break;
                    }

                    System.out.print("New Branch: ");
                    String b = sc.nextLine();

                    manager.updateStudent(uid, n, a, b);
                    break;

                case 5:
                    System.out.print("Enter ID to delete: ");
                    manager.deleteStudent(sc.nextInt());
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }
    }
}
