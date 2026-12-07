
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        manager.loadFromFile();

        int choice = 0;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Save Records");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Marks: ");
                        double marks = Double.parseDouble(sc.nextLine());

                        manager.addStudent(id, name, age, marks);
                        break;

                    case 2:
                        manager.viewStudents();
                        break;

                    case 3:
                        System.out.print("Enter Student ID: ");
                        id = Integer.parseInt(sc.nextLine());
                        manager.searchStudent(id);
                        break;

                    case 4:
                        System.out.print("Enter Student ID: ");
                        id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Name: ");
                        name = sc.nextLine();

                        System.out.print("Enter New Age: ");
                        age = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter New Marks: ");
                        marks = Double.parseDouble(sc.nextLine());

                        manager.updateStudent(id, name, age, marks);
                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        id = Integer.parseInt(sc.nextLine());
                        manager.deleteStudent(id);
                        break;

                    case 6:
                        manager.saveToFile();
                        break;

                    case 7:
                        manager.saveToFile();
                        System.out.println("Thank you for using the system!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter valid numeric input!");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 7);

        sc.close();
    }
}
