import java.time.LocalDate;
import java.time.Period;

class EmployeeService {
    String name;
    double salary;
    LocalDate hireDate;

    EmployeeService(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    int yearsOfService() {
        return Period.between(hireDate, LocalDate.now()).getYears();
    }

    void display() {
        System.out.println("Name: " + name + ", Salary: " + salary + ", Years of Service: " + yearsOfService());
    }
}

public class Main9 {
    public static void main(String[] args) {
        EmployeeService e = new EmployeeService("Alice", 50000, LocalDate.of(2020, 5, 1));
        e.display();
    }
}
