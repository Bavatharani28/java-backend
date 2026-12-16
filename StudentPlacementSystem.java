import java.util.*;
import java.util.function.*;

class Student {
    int id;
    String name;
    double cgpa;
    int arrears;

    Student(int id, String name, double cgpa, int arrears) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
        this.arrears = arrears;
    }

}

public class StudentPlacementSystem {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student(1, "ALice", 9.0, 0));
        studentList.add(new Student(2, "Bob", 8.5, 1));
        studentList.add(new Student(3, "Charlie", 7.5, 2));
        studentList.add(new Student(4, "David", 9.5, 0));
        studentList.add(new Student(5, "Eve", 8.0, 1));
        studentList.add(new Student(6, "Frank", 7.0, 3));
        studentList.add(new Student(7, "Grace", 9.2, 0));
        studentList.add(new Student(8, "Heidi", 8.8, 1));
        studentList.add(new Student(9, "Ivan", 7.8, 2));
        studentList.add(new Student(10, "Judy", 9.8, 0));
        Consumer<Student> displayAllStudents = student -> System.out.println("ID : " + student.id + ", Name : "
                + student.name + ", CGPA : " + student.cgpa + ", Arrears : " + student.arrears);
        Predicate<Student> isEligible = student -> student.cgpa >= 7.5 && student.arrears == 0;
        Predicate<Student> isNotEligible = isEligible.negate(); // Negate the eligibility predicate to get not eligible
                                                                // students
        Function<Student, String> nameOfStudents = student -> student.name.toUpperCase();
        while (true) {
            System.out.println("1. Display all students");
            System.out.println("2. Display eligible students");
            System.out.println("3. Display not eligible students");
            System.out.println("4. Display names of all students in uppercase");
            System.out.println("5. Exit");
            System.out.println("Enter your choice : ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("All Students : ");
                    for (Student student : studentList) {
                        displayAllStudents.accept(student);
                    }
                    break;
                case 2:
                    System.out.println("Eligible Students : ");
                    int count = 0;
                    for (Student student : studentList) {
                        if (isEligible.test(student)) {
                            displayAllStudents.accept(student);
                            count++;
                        }
                    }
                    System.out.println("Total eligible students : " + count);
                    break;
                case 3:
                    System.out.println("Not Eligible Students : ");
                    for (Student student : studentList) {
                        if (isNotEligible.test(student))
                            displayAllStudents.accept(student);
                    }
                    break;
                case 4:
                    System.out.println("Names of all students in uppercase : ");
                    List<String> names = new ArrayList<>();
                    for (Student student : studentList) {
                        names.add(nameOfStudents.apply(student));
                    }
                    names.forEach(System.out::println);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
