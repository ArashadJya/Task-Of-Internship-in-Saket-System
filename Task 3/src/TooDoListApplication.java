import java.util.ArrayList;
import java.util.Scanner;

class Task {
    String name;
    boolean completed;

    Task(String name) {
        this.name = name;
        this.completed = false;
    }
}

 class TodoListApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();

        while (true) {
            System.out.println("---- TO-DO LIST MENU ----");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task as Completed");
            System.out.println("4. Delete Task");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Task Name: ");
                    String taskName = sc.nextLine();
                    tasks.add(new Task(taskName));
                    System.out.println("Task Added Successfully!");
                    break;

                case 2:
                    if (tasks.isEmpty()) {
                        System.out.println("No Tasks Available!");
                    } else {
                        System.out.println("Tasks:");
                        for (int i = 0; i < tasks.size(); i++) {
                            Task t = tasks.get(i);
                            String status = t.completed ? "Completed" : "Pending";
                            System.out.println((i + 1) + ". " + t.name + " [" + status + "]");
                        }
                    }
                    break;

                case 3:
                    if (tasks.isEmpty()) {
                        System.out.println("No Tasks Available!");
                    } else {
                        System.out.print("Enter Task Number to Complete: ");
                        int taskNo = sc.nextInt();

                        if (taskNo >= 1 && taskNo <= tasks.size()) {
                            tasks.get(taskNo - 1).completed = true;
                            System.out.println("Task Marked as Completed!");
                        } else {
                            System.out.println("Invalid Task Number!");
                        }
                    }
                    break;

                case 4:
                    if (tasks.isEmpty()) {
                        System.out.println("No Tasks Available!");
                    } else {
                        System.out.print("Enter Task Number to Delete: ");
                        int taskNo = sc.nextInt();

                        if (taskNo >= 1 && taskNo <= tasks.size()) {
                            tasks.remove(taskNo - 1);
                            System.out.println("Task Deleted Successfully!");
                        } else {
                            System.out.println("Invalid Task Number!");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank You for Using To-Do List App!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        }
    }
}
