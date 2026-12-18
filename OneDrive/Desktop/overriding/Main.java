class Employee {
    int empId;
    String empName;

    Employee(int empId, String empName) {
        this.empId = empId;
        this.empName = empName;
    }

    protected double calculateSalary() {
        return 0;
    }
}

class PermanentEmployee extends Employee {
    double basicSalary;

    PermanentEmployee(int id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    @Override
    protected double calculateSalary() {
        return basicSalary + (basicSalary * 0.20) + (basicSalary * 0.10);
    }
}

class ContractEmployee extends Employee {
    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name, int workingDays, double dailyWage) {
        super(id, name);
        this.workingDays = workingDays;
        this.dailyWage = dailyWage;
    }

    @Override
    protected double calculateSalary() {
        return workingDays * dailyWage;
    }
}

class Intern extends Employee {

    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    protected double calculateSalary() {
        return 12000;
    }
}

public class Main {
    public static void main(String[] args) {

        Employee e;

        e = new PermanentEmployee(101, "Arun", 30000);
        System.out.println("Permanent Employee Salary: " + e.calculateSalary());

        e = new ContractEmployee(102, "Kumar", 20, 1000);
        System.out.println("Contract Employee Salary: " + e.calculateSalary());

        e = new Intern(103, "Priya");
        System.out.println("Intern Salary: " + e.calculateSalary());
    }
}