
import java.util.ArrayList;
import java.util.Scanner;

    public class ToDoList {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            ArrayList<String> tasks = new ArrayList<>();

            while(true){
                System.out.println("\n--- TO DO LIST ---");
                System.out.println("1. Add Task");
                System.out.println("2. View Tasks");
                System.out.println("3. Delete Task");
                System.out.println("4. Exit");
                System.out.println("Choose option:");

                int choice = sc.nextInt();
                sc.nextLine();

                if(choice == 1){
                    System.out.println("Enter task:");
                    String task = sc.nextLine();
                    tasks.add(task);
                    System.out.println("Task added!");

                } else if(choice == 2){
                    System.out.println("Your Tasks:");
                    if(tasks.isEmpty()){
                        System.out.println("No tasks yet!");
                    } else {
                        for(int i = 0; i < tasks.size(); i++){
                            System.out.println((i+1) + ". " + tasks.get(i));
                        }
                    }

                } else if(choice == 3){
                    System.out.println("Enter task number to delete:");
                    int num = sc.nextInt();
                    tasks.remove(num-1);
                    System.out.println("Task deleted!");

                } else if(choice == 4){
                    System.out.println("Goodbye!");
                    break;
                }
            }
        }
    }

