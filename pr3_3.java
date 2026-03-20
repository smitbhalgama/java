class pr3_3 {

    // Data members
    private int empCode;
    private String name;
    private String designation;
    private double basicPay;

    // Constructor
    pr3_3(int code, String n, String desig, double basic) {
        empCode = code;
        name = n;
        designation = desig;
        basicPay = basic;
    }

    // Method to calculate and display salary details
    public void calculateSalary() {

        double hra = 0.10 * basicPay; // 10% HRA
        double da = 0.45 * basicPay; // 45% DA
        double totalPay = basicPay + hra + da;

        System.out.println("\nEmployee Code: " + empCode);
        System.out.println("Name: " + name);
        System.out.println("Designation: " + designation);
        System.out.println("Basic Pay: " + basicPay);
        System.out.println("HRA (10%): " + hra);
        System.out.println("DA (45%): " + da);
        System.out.println("Total Pay: " + totalPay);
    }

    public static void main(String[] args) {

        // Creating three employee objects
        pr3_3 emp1 = new pr3_3(101, "Rahul", "Manager", 50000);
        pr3_3 emp2 = new pr3_3(102, "Priya", "Engineer", 40000);
        pr3_3 emp3 = new pr3_3(103, "Amit", "Clerk", 30000);

        // Calculating salary details
        emp1.calculateSalary();
        emp2.calculateSalary();
        emp3.calculateSalary();
    }

}
