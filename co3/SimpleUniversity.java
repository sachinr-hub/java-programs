// Base class
class Person {
    String name;
    
    Person(String name) {
        this.name = name;
    }
    
    void introduce() {
        System.out.println("I am " + name);
    }
}

// Inheritance: Student extends Person
class Student extends Person {
    Student(String name) {
        super(name);
    }
    
    @Override
    void introduce() {
        System.out.println("I am student " + name);
    }
}

// Inheritance: Professor extends Person
class Professor extends Person {
    Professor(String name) {
        super(name);
    }
    
    @Override
    void introduce() {
        System.out.println("I am Professor " + name);
    }
}

// Course class (association with Student)
class Course {
    String courseName;
    Student student;
    
    Course(String courseName) {
        this.courseName = courseName;
    }
    
    void enroll(Student student) {
        this.student = student;
    }
    
    void showCourseInfo() {
        System.out.println(courseName + " has student: " + (student != null ? student.name : "No student enrolled"));
    }
}

// Department class (composition of Professors and Courses)
class Department {
    String name;
    Professor professor;
    Course course;
    
    Department(String name, Professor professor, Course course) {
        this.name = name;
        this.professor = professor;
        this.course = course;
    }
    
    void showDepartmentInfo() {
        System.out.println("Department: " + name);
        System.out.println("Professor: " + professor.name);
        System.out.println("Course: " + course.courseName);
    }
}

// Main class
public class SimpleUniversity {
    public static void main(String[] args) {
        // Create objects
        Professor prof = new Professor("Dr. Lee");
        Student student = new Student("Alice");
        Course course = new Course("Math 101");
        course.enroll(student);  // Association
        
        Department dept = new Department("Science", prof, course);
        
        // Polymorphism: Person array
        Person[] people = { prof, student };
        for (Person p : people) {
            p.introduce();
        }
        
        // Show details
        course.showCourseInfo();
        dept.showDepartmentInfo();
    }
}
