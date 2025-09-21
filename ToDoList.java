import java.io.*;
import java.util.*;

class ToDoList {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        ArrayList<Task> l = new ArrayList<Task>();


        System.out.println("--------------------------");
        System.out.println("    --> To-Do List <--");
        System.out.println("--------------------------");

        int choice  = 0;

        while (true) { 

            System.out.println("--------------------------");
            System.out.println("Choose a Option:");
            System.out.println("1. Add Task");
            System.out.println("2. View Task");
            System.out.println("3. Update Task");
            System.out.println("4. Remove Task");
            System.out.println("5. Mark as Completed");
            System.out.println("6. Save to File");
            System.out.println("7. Exit");

            System.out.print("--> ");
            choice = scan.nextInt();
            scan.nextLine();

            switch(choice) {
                case 1: System.out.println("Enter the Task description: ");
                Task t1 = new Task(scan.nextLine(), false);
                l.add(t1);
                break;

                case 2: System.out.println("Task List: ");
                for(int i=0; i<l.size(); i++) {
                    System.out.println((i+1)+ ") " +l.get(i));
                }
                break;

                case 3: System.out.println("Enter the Task Number: ");
                int num = scan.nextInt();
                scan.nextLine();
                t1 = l.get(num-1);
                System.out.println("Enter the Task Description: ");
                Task t2 = new Task(scan.nextLine(), t1.isCompleted);
                l.set(num-1, t2);
                break;

                case 4: System.out.println("Enter the Task Number: ");
                int rem = scan.nextInt();
                l.remove(rem-1);
                break;

                case 5: System.out.println("Enter the Task Number: ");
                int mark = scan.nextInt();
                t1 = l.get(mark-1);
                t1.isCompleted = true;
                break;

                case 6:
                try {
                    PrintWriter writer = new PrintWriter(new FileWriter("tasks.txt"));
                    for (Task t : l) {
                        writer.println(t.description + " | " + (t.isCompleted ? "Completed" : "Pending"));
                    }
                    writer.close();
                    System.out.println("Tasks saved successfully!");
                } catch (IOException e) {
                    System.out.println("Error saving tasks: " + e.getMessage());
                }
                break;
                
                case 7: System.out.println("Thank You");
                System.exit(0);
            }
        }
    }
}