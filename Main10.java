import java.util.ArrayList;

class Student {
    String name;
    String grade;
    ArrayList<String> courses = new ArrayList<>();

    Student(String name, String grade) {
        this.name = name;
        this.grade = grade;
    }

    void addCourse(String course) {
        courses.add(course);
        System.out.println(course + " added.");
    }

    void removeCourse(String course) {
        courses.remove(course);
        System.out.println(course + " removed.");
    }

    void display() {
        System.out.println("Name: " + name + ", Grade: " + grade + ", Courses: " + courses);
    }
}

public class Main10 {
    public static void main(String[] args) {
        Student s = new Student("Bob", "A");
        s.addCourse("Math");
        s.addCourse("Physics");
        s.display();

        s.removeCourse("Math");
        s.display();
    }
}
