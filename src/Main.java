import java.util.Scanner;

public class Main {

    // ---------- VALIDATION METHODS ----------

    private static String getValidId(Scanner sc) {
        while (true) {
            System.out.print("Enter ID: ");
            String id = sc.nextLine().trim();
            if (!id.isEmpty()) return id;
            System.out.println("❌ ID cannot be empty!");
        }
    }

    private static int getValidAge(Scanner sc) {
        while (true) {
            System.out.print("Enter Age: ");
            String input = sc.nextLine();
            try {
                int age = Integer.parseInt(input);
                if (age > 0 && age <= 120) return age;
            } catch (Exception e) {}
            System.out.println("❌ Enter valid age (1–120)");
        }
    }

    private static String getValidEmail(Scanner sc) {
        while (true) {
            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            if (email.contains("@") && email.contains(".")) return email;
            System.out.println("❌ Invalid email!");
        }
    }

    // ---------- ADMIN LOGIN ----------
    private static boolean adminLogin(Scanner sc) {
        System.out.println("===== ADMIN LOGIN =====");
        System.out.print("Username: ");
        String user = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        return user.equals("admin") && pass.equals("admin123");
    }

    // ---------- MAIN ----------
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        if (!adminLogin(sc)) {
            System.out.println("❌ Invalid credentials. Exiting...");
            return;
        }

        StudentService service = new StudentService();
        int choice = 0;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by Department");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("❌ Enter valid number!");
                continue;
            }

            switch (choice) {

                case 1:
                    String id = getValidId(sc);
                    if (service.isDuplicateId(id)) {
                        System.out.println("❌ ID already exists!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    int age = getValidAge(sc);
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    String email = getValidEmail(sc);

                    service.addStudent(new Student(id, name, age, dept, email));
                    break;

                case 2:
                    service.viewStudents();
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    service.searchStudent(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter Department: ");
                    service.searchByDepartment(sc.nextLine());
                    break;

                case 5:
                    System.out.print("Enter ID to Update: ");
                    String uid = sc.nextLine();

                    System.out.println("1. Name  2. Age  3. Department  4. Email");
                    System.out.print("Choose field: ");
                    int opt = Integer.parseInt(sc.nextLine());

                    service.updateMultiple(uid, opt, sc);
                    break;

                case 6:
                    System.out.print("Enter ID to Delete: ");
                    String delId = sc.nextLine();
                    System.out.print("Confirm delete? (yes/no): ");
                    if (sc.nextLine().equalsIgnoreCase("yes"))
                        service.deleteStudent(delId);
                    else
                        System.out.println("❌ Cancelled");
                    break;

                case 7:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("❌ Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
