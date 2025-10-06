import java.util.*;

abstract class Employee {
    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public abstract void giveRaise();

    @Override
    public String toString() {
        return name + " - Salary: $" + String.format("%.2f", salary);
    }
}

// Developer
class Developer extends Employee {
    public Developer(String name, double salary) {
        super(name, salary);
    }

    @Override
    public void giveRaise() {
        salary *= 1.10; // 10%
    }
}

// Manager
class Manager extends Employee {
    public Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    public void giveRaise() {
        salary *= 1.20; // 20%
    }
}

public class EmployeeManagementSystem {
    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public void printPayroll() {
        System.out.println("\n--- Company Payroll ---");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    public void giveAllRaises() {
        for (Employee e : employees) {
            e.giveRaise();
        }
    }

    public void listManagers() {
        System.out.println("\n--- Managers ---");
        for (Employee e : employees) {
            if (e instanceof Manager) {
                System.out.println(e);
            }
        }
    }

    public double totalPayroll() {
        double total = 0;
        for (Employee e : employees) {
            total += e.salary;
        }
        return total;
    }

    public static void main(String[] args) {
        EmployeeManagementSystem company = new EmployeeManagementSystem();

        company.addEmployee(new Developer("Ali", 3000));
        company.addEmployee(new Developer("Mona", 3500));
        company.addEmployee(new Manager("Sara", 5000));
        company.addEmployee(new Manager("Omar", 6000));

        company.printPayroll();

        company.giveAllRaises();

        System.out.println("\nAfter Raises:");
        company.printPayroll();

        company.listManagers();

        System.out.println("\nTotal Company Payroll: $" + String.format("%.2f", company.totalPayroll()));
    }
}