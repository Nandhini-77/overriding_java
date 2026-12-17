class Employee {

    int employeeId;
    String employeeName;
    double salary;

    static int nextId = 1001;
    static int totalEmployees = 0;

    Employee(String name, double sal) {
        employeeId = nextId++;
        employeeName = name;
        salary = sal;

        totalEmployees++;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: Rs." + salary);
        System.out.println("-------------------------");
    }

    static void displayTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);
    }
}

public class EmployeePayrollManagement {

    public static void main(String[] args) {

        Employee e1 = new Employee("Nandhini", 25000);
        Employee e2 = new Employee("Rahul", 30000);
        Employee e3 = new Employee("Priya", 28000);
        Employee e4 = new Employee("Arun", 35000);
        Employee e5 = new Employee("Kumar", 40000);

        System.out.println("EMPLOYEE PAYROLL DETAILS");
        System.out.println("=========================");

        e1.displayDetails();
        e2.displayDetails();
        e3.displayDetails();
        e4.displayDetails();
        e5.displayDetails();

        Employee.displayTotalEmployees();
    }
}