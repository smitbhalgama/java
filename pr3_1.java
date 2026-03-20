class pr3_1 {
    // Instance variables
    String name;
    int age;
    double salary;

    // Constructor
    pr3_1(String n, int a, double s) {
        name = n;
        age = a;
        salary = s;
    }

    // Method to display details
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        // Creating object using new operator
        pr3_1 p1 = new pr3_1("Rahul", 22, 45000.50);

        // Displaying values
        p1.display();
    }
}
