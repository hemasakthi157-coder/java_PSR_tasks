
import java.util.Scanner;

class EmployeeRole {
    int id;
    String name;
    double basicSalary;

    EmployeeRole(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends EmployeeRole {
    Developer(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + basicSalary * 20 / 100;
    }
}

class Manager extends EmployeeRole {
    Manager(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + basicSalary * 40 / 100;
    }
}

public class RoleSalary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String type = sc.nextLine();

        int id = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();

        double salary = sc.nextDouble();

        EmployeeRole e;

        if (type.equalsIgnoreCase("Developer")) {
            e = new Developer(id, name, salary);
        } else {
            e = new Manager(id, name, salary);
        }

        System.out.println("Employee Name: " + name);
        System.out.println("Role: " + type);
        System.out.println("Total Salary: " + e.calculateSalary());

        sc.close();
    }
}
