import java.util.Scanner;

public class PayrollSystem{
    static Scanner sc = new Scanner(System.in);
    static String[] names = new String[10];
    static int[] hours = new int[10];
    static double[] rate = new double[10];
    static double[] salary = new double[10];
    static int count = 0;

    public static void main(String[] args) {
        if (login()) {
            int choice;
            do {
                System.out.println("\n--- SIMPLE PAYROLL SYSTEM ---");
                System.out.println("1. Add Employee");
                System.out.println("2. View Payroll");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1 -> addEmployee();
                    case 2 -> displayPayroll();
                    case 3 -> System.out.println("Exiting program...");
                    default -> System.out.println("Invalid choice!");
                }
            } while (choice != 3);
        } else {
            System.out.println("Login failed!");
        }
    }

    static boolean login() {
        System.out.print("Enter username: ");
        String user = sc.next();
        System.out.print("Enter password: ");
        String pass = sc.next();
        return user.equals("admin") && pass.equals("1234");
    }

    static void addEmployee() {
        System.out.print("Enter name: ");
        names[count] = sc.next();
        System.out.print("Enter hours worked: ");
        hours[count] = sc.nextInt();
        System.out.print("Enter hourly rate: ");
        rate[count] = sc.nextDouble();
        salary[count] = hours[count] * rate[count];
        count++;
        System.out.println("Employee added successfully!");
    }

    static void displayPayroll() {
        System.out.println("\n--- PAYROLL RECORDS ---");
        for (int i = 0; i < count; i++) {
            System.out.println("Name: " + names[i]);
            System.out.println("Hours Worked: " + hours[i]);
            System.out.println("Hourly Rate: " + rate[i]);
            System.out.println("Total Salary: " + salary[i]);
            System.out.println("---------------------------");
        }
    }
}
