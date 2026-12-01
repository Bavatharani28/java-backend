import java.util.*;

public class TaskQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<Character> queue = new ArrayDeque<>();
        while (true) {
            int choice;
            System.out.println("1.Add task");
            System.out.println("2.Process the next task");
            System.out.println("3.View the pending tasks");
            System.out.print("Enter your choice : ");
            choice = sc.nextInt();
            if (choice == 1) {
                System.out.print("Enter task : ");
                char task = sc.next().charAt(0);
                queue.offer(task);
            } else if (choice == 2) {
                if (queue.isEmpty()) {
                    System.out.println("No task to process");
                } else {
                    System.out.println("Processing task : " + queue.poll());
                }
            } else if (choice == 3) {
                if (queue.isEmpty()) {
                    System.out.println("No pending tasks");
                } else {
                    System.out.println("Pending tasks : " + queue);
                }
            } else if (choice == 4) {
                System.out.println("Exiting the program");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }

    }
}
