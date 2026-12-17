import java.util.*;
import java.util.stream.*;

class Student {
    int id;
    String name;
    int marks;

    public Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

public class StudentAcademicReportSystem {
    public static void main(String[] a) {
        Scanner sc = new Scanner(System.in);

        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student(1, "Alice", 85));
        studentList.add(new Student(2, "Bob", 90));
        studentList.add(new Student(3, "Charlie", 75));
        studentList.add(new Student(4, "David", 80));
        studentList.add(new Student(5, "Eve", 95));
        studentList.add(new Student(6, "Frank", 70));

        while (true) {
            System.out.println("1. Display all passed students");
            System.out.println("2. Sort the students based on marks");
            System.out.println("3. Average marks of all students");
            System.out.println("4. Search for a student by id");
            System.out.println("5. Display all students name in uppercase");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Passed Students:");
                    List<Student> passedStudents = studentList.stream()
                            .filter(student -> student.marks >= 50)
                            .collect(Collectors.toList());
                    System.out.println(passedStudents.size());
                    passedStudents.forEach(student -> System.out.println("Id " + student.id));
                    break;
                case 2:
                    System.out.println("Sorting the students");
                    studentList.stream()
                            .sorted((s1, s2) -> Integer.compare(s2.marks, s1.marks))
                            .forEach(student -> System.out.println("Name " + student.name + " Marks " + student.marks));
                    break;
                case 3:
                    System.out.println("Average marks:");
                    double avg = studentList.stream()
                            .mapToInt(student -> student.marks)
                            .average()
                            .orElse(0.0);
                    System.out.println(avg);
                    break;
                case 4:
                    System.out.println("Enter the student id to search:");
                    int searchId = sc.nextInt();
                    Optional<Student> studentOptional = studentList.stream()
                            .filter(student -> student.id == searchId)
                            .findFirst();
                    if (studentOptional.isPresent()) {
                        Student student = studentOptional.get();
                        System.out.println("Student found: Id " + student.id + ", Name " + student.name + ", Marks "
                                + student.marks);
                    } else {
                        System.out.println("Student not found");
                    }
                    break;
                case 5:
                    System.out.println("Students names in uppercase : ");
                    studentList.stream().map(student -> student.name.toUpperCase()).forEach(System.out::println);
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }
}
