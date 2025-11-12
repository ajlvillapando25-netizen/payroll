import java.util.Scanner;

public class ToyotaPayrollSystem {

    /* Maximum number of employees allowed to be add */
    public static final int MaxEmployees = 20;

    // Arrays to store employee details //
    static String[] names = new String[MaxEmployees];
    static String[] ID = new String[MaxEmployees];
    static String[] departments = new String[MaxEmployees];
    static String[] positions = new String[MaxEmployees];
    static double[] hoursWorked = new double[MaxEmployees];
    static double[] rates = new double[MaxEmployees];
    static double[] grossPay = new double[MaxEmployees];
    static double[] deductions = new double[MaxEmployees];
    static double[] netPay = new double[MaxEmployees];

    /* First Part: Login Feature */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final String correctUsername = "admin"; // default username
        final String correctPassword = "12345"; // default password
        int attempts = 3;

        // welcome message
        System.out.println("~ Welcome to Toyota Payroll System! ~");

        while (attempts > 0) {
            System.out.print("\nEnter Username: ");
            String username = scanner.nextLine();
            System.out.print("Enter Password: ");
            String password = scanner.nextLine();

            if (username.equals(correctUsername) && password.equals(correctPassword)) {
                System.out.println("Login Successful! Hi, " + username + ".");
                break;
            } else {
                attempts--;
                if (attempts > 0) {
                    System.out.println("Invalid login. Please try again. Attempts left: " + attempts);
                } else {
                    System.out.println("Access Denied. Please contact Toyota HR Office.");
                    System.exit(0);
                }
            }
        }

        int totalEmployees = 0;

        /* Second Part: Main Menu Feature */
        while (true) {
            System.out.println("\n--- Toyota Payroll Main Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // to add new line

            switch (choice) {
                case 1:
                    int added = inputEmployeeDetails(totalEmployees);
                    totalEmployees += added;
                    computePayroll(totalEmployees);

                    // After first payroll computation, show extended main menu
                    extendedMainMenu(totalEmployees);
                    return; // exit initial menu loop after entering extended menu

                case 2:
                    System.out.println("Thank you for visiting the Toyota Payroll System.");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Please select 1 or 2.");
            }
        }
    }

    /* Third Part: Input Employee Details */
    public static int inputEmployeeDetails(int startIndex) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter the number of Toyota employees to add: ");
        int numEmployees = scanner.nextInt();
        scanner.nextLine(); // to add new line

        for (int i = 0; i < numEmployees; i++) {
            int index = startIndex + i;
            System.out.println("\n--- Enter Employee " + (index + 1) + " Details ---");

            System.out.print("Employee Full Name: ");
            names[index] = scanner.nextLine();

            while (true) {
                System.out.print("Employee ID (ex. A123): "); // it must consist of one uppercase letter & 3 digit number
                String inputID = scanner.nextLine();
                if (inputID.matches("[A-Z][0-9]{3}")) {
                    ID[index] = inputID;
                    break;
                } else {
                    System.out.println("Invalid ID format! Please try again.");
                }
            }

            System.out.println("\nSelect Department:");
            System.out.println("1. Production");
            System.out.println("2. Sales");
            System.out.println("3. Maintenance");
            System.out.println("4. HR");
            int DeptChoice;
            while (true) {
                System.out.print("Enter Department (1-4): ");
                DeptChoice = scanner.nextInt();
                if (DeptChoice >= 1 && DeptChoice <= 4) break;
                System.out.println("Invalid choice! Please enter 1-4 only.");
            }
            switch (DeptChoice) {
                case 1: departments[index] = "Production"; break;
                case 2: departments[index] = "Sales"; break;
                case 3: departments[index] = "Maintenance"; break;
                case 4: departments[index] = "HR"; break;
            }

            System.out.println("\nSelect Position:");
            System.out.println("1. Manager");
            System.out.println("2. Engineer");
            System.out.println("3. Accountant");
            System.out.println("4. Automotive Technician");
            System.out.println("5. Staff");
            int PosChoice;
            while (true) {
                System.out.print("Enter Position (1-5): ");
                PosChoice = scanner.nextInt();
                if (PosChoice >= 1 && PosChoice <= 5) break;
                System.out.println("Invalid choice! Please enter 1-5 only.");
            }
            switch (PosChoice) {
                case 1: positions[index] = "Manager"; rates[index] = 239; break;
                case 2: positions[index] = "Engineer"; rates[index] = 95; break;
                case 3: positions[index] = "Accountant"; rates[index] = 205; break;
                case 4: positions[index] = "Automotive Technician"; rates[index] = 100; break;
                case 5: positions[index] = "Staff"; rates[index] = 85; break;
            }

            System.out.print("\nTotal Hours Worked for the Week: ");
            hoursWorked[index] = scanner.nextDouble();
            scanner.nextLine();

            System.out.println("\nEmployee Added Successfully!");
        }

        return numEmployees;
    }

    /* Fourth Part: Computation of Payroll */
    public static void computePayroll(int numEmployees) {
        for (int i = 0; i < numEmployees; i++) {
            grossPay[i] = hoursWorked[i] * rates[i];
            deductions[i] = grossPay[i] * 0.10;
            netPay[i] = grossPay[i] - deductions[i];
        }
        System.out.println("\nPayroll Computed Successfully!");
    }

    /* Fifth & Sixth Part: Displaying Payroll, Search ID/Name, & Terminating the Program */
    public static void extendedMainMenu(int totalEmployees) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Toyota Payroll Main Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees Payroll Details");
            System.out.println("3. Search Employee by Name or ID");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    int added = inputEmployeeDetails(totalEmployees);
                    totalEmployees += added;
                    computePayroll(totalEmployees);
                    break;
                case 2:
                    displayAllPayroll(totalEmployees);
                    break;
                case 3:
                    searchEmployee(totalEmployees);
                    break;
                case 4:
                    System.out.println("Thank you for using Toyota Payroll System! Have a nice day.");
                    return;
                default:
                    System.out.println("Invalid choice! Please select 1-4.");
            }
        }
    }

    public static void displayAllPayroll(int numEmployees) {
        if (numEmployees == 0) {
            System.out.println("\nNo employee records found.");
            return;
        }
        System.out.println("\n--- All Employees Payroll Details ---");
        System.out.println("+----------------------+--------+------------+---------------------------+------------+------------+------------+");
        System.out.printf("| %-20s | %-6s | %-10s | %-25s | %-10s | %-10s | %-10s |%n",
                "Name", "ID", "Department", "Position", "Gross Pay", "Deductions", "Net Pay");
        System.out.println("+----------------------+--------+------------+---------------------------+------------+------------+------------+");
        for (int i = 0; i < numEmployees; i++) {
            System.out.printf("| %-20s | %-6s | %-10s | %-25s | %10.2f | %10.2f | %10.2f |%n",
                    names[i], ID[i], departments[i], positions[i], grossPay[i], deductions[i], netPay[i]);
        }
        System.out.println("+----------------------+--------+------------+---------------------------+------------+------------+------------+");
    }

    public static void searchEmployee(int numEmployees) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEnter Employee Name or ID to search: ");
        String query = scanner.nextLine();
        boolean found = false;
        for (int i = 0; i < numEmployees; i++) {
            if (names[i].equalsIgnoreCase(query) || ID[i].equalsIgnoreCase(query)) {
                System.out.println("\n--- Employee Payroll Record Found ---");
                System.out.println("+----------------------+--------+------------+---------------------------+------------+------------+------------+");
                System.out.printf("| %-20s | %-6s | %-10s | %-25s | %-10s | %-10s | %-10s |%n",
                        "Name", "ID", "Department", "Position", "Gross Pay", "Deductions", "Net Pay");
                System.out.println("+----------------------+--------+------------+---------------------------+------------+------------+------------+");
                System.out.printf("| %-20s | %-6s | %-10s | %-25s | %10.2f | %10.2f | %10.2f |%n",
                        names[i], ID[i], departments[i], positions[i], grossPay[i], deductions[i], netPay[i]);
                System.out.println("+----------------------+--------+------------+---------------------------+------------+------------+------------+");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No matching record found.");
        }
    }
}

