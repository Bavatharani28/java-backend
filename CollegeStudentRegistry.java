import java.util.*;

class Box<T> {
    T value;

    Box(T value) {
        this.value = value;
    }

    void setValue(T value) {
        this.value = value;
    }

    T getValue() {
        return value;
    }
}

class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Student student = (Student) obj;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

public class CollegeStudentRegistry {
    static HashSet<Student> studentList = new HashSet<>();
    static Scanner sc = new Scanner(System.in);
    static int id;
    static String name;
    static boolean found;

    static void addStudent() {
        System.out.println("Enter Student Id");
        id = sc.nextInt();
        System.out.println("Enter Student Name");
        name = sc.next();
        Student s = new Student(id, name);
        for (Student student : studentList) {
            if (student.equals(s)) {
                System.out.println("Student already exists");
                return;
            }
        }
        studentList.add(s);
        System.out.println("Student Added Successfully");
    }

    static void displayStudent() {
        for (Student student : studentList) {
            System.out.println("Id :" + student.id + " Name :" + student.name);
        }
        System.out.println("These are the students in the registry");
    }

    static void searchStudent() {
        System.out.println("Enter Student Id for search");
        id = sc.nextInt();
        found = false;
        for (Student student : studentList) {
            if (student.id == id) {
                System.out.println("Id :" + student.id + " Name :" + student.name);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Student not found");
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        List<Box<Integer>> box1 = new ArrayList<>();
        box1.add(new Box<>(9));
        box1.add(new Box<>(10));
        System.out.println(box1.get(0).getValue());
        box1.add(new Box<>(12));
        System.out.println(box1.get(2).getValue());
        while (true) {
            System.out.println("1 for add student");
            System.out.println("2 for display student");
            System.out.println("3 for search student");
            System.out.println("4 for exit");
            System.out.println("Enter choice");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudent();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    System.out.println("Exit");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }

    }
}
