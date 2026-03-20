import java.util.Scanner;

class pr3_2 {

    // Private instance variables
    private String employeeName;
    private double employeeSalary;

    // Method to read employee data
    public void readEmployeeData() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Employee Name: ");
        employeeName = sc.nextLine();

        System.out.print("Enter Employee Salary: ");
        employeeSalary = sc.nextDouble();
    }

    // Method to display employee data
    public void displayEmployeeData() {
        System.out.println("\nEmployee Details:");
        System.out.println("Name: " + employeeName);
        System.out.println("Salary: " + employeeSalary);
    }

    // Main method
    public static void main(String[] args) {

        // Object creation using new operator
        pr3_2 emp1 = new pr3_2();

        // Method invocation
        emp1.readEmployeeData();
        emp1.displayEmployeeData();
    }
}
