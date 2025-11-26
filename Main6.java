class Employee {
    String name;
    String jobTitle;
    double salary;

    Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    void updateSalary(double increment) {
        salary += increment;
    }

    void display() {
        System.out.println("Name: " + name + ", Job: " + jobTitle + ", Salary: " + salary);
    }
}

public class Main6 {
    public static void main(String[] args) {
        Employee e1 = new Employee("Alice", "Developer", 50000);
        Employee e2 = new Employee("Bob", "Manager", 70000);

        e1.updateSalary(5000);
        e2.updateSalary(10000);

        e1.display();
        e2.display();
    }
}
