class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee() {
        id = 0;
        name = "Not Assigned";
        department = "Not Assigned";
        salary = 0.0;
    }

    Employee(String name, double salary) {
        this.id = 0;
        this.name = name;
        this.department = "Not Assigned";
        this.salary = salary;
    }

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.printf("Salary: Rs. %.2f\n", salary);
    }
}

public class EmployeeDemo {

    public static void main(String[] args) {

        Employee emp1 = new Employee();

        Employee emp2 = new Employee("Amit", 45000);

        Employee emp3 = new Employee(101, "Neha", "IT", 60000);

        System.out.println("Employee 1:");
        emp1.display();

        System.out.println("\nEmployee 2:");
        emp2.display();

        System.out.println("\nEmployee 3:");
        emp3.display();
    }
}