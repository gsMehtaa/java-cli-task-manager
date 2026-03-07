import java.sql.Array;
import java.util.ArrayList;
import java.util.Scanner;
import java.awt.*;

/*
Task Manager: Base Version (v1)
     - Add a Task (Task name, Date, Time (Optional))
     - Remove a Task (Ex. Not needed anymore)
     - View All Pending Tasks (Check what you have to do for the day)
     - Mark task as compelete (Task has been completed)
     - Close Program
 */
//test commit push

public  class TaskManager{

   static boolean running = true;
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> savedTasks = new ArrayList<>();
    static String userInput;
    static  String taskName;
    static String taskDate;


    public  static void showMenu(){
        System.out.println("TASK MANAGER - MANAGE YOUR DAILY LIFE");
        System.out.println("-------------------------------------");
        System.out.println();
        System.out.println("1. Add a Task");
        System.out.println("2. Remove a Task");
        System.out.println("3. View Tasks");
        System.out.println("4. Exit");
        System.out.println("Choose an Option:");
    }
    public static void userChoice(){
        int choice = 0;
        userInput = scanner.nextLine();
        try{
            choice = Integer.parseInt(userInput);
        }
        catch (NumberFormatException e){
            System.out.println("Invalid input. Please enter a Number");
        }

       if (choice == 1){
           addTask();
       }
       else if (choice == 2){
           removeTask();
        }
       else if (choice == 3) {
          viewTask();
       }
       else if (choice == 4) {
            Exit();
            running = false;
       }

    }
    public static void addTask(){      //add a task to the list of tasks

        System.out.println("Name of Task: ");
        taskName = scanner.nextLine();

        System.out.println("For What Day: ");
        taskDate = scanner.nextLine();

        String tasks = (taskName + " - " + taskDate);

        System.out.println("Your Task "+ taskName + " is set for " + taskDate + " (Saved) ");
        savedTasks.add(tasks);

        System.out.println("Would you like to return to the main menu? Type 1 for yes and 2 for Exit");
        userInput = scanner.nextLine();
        int choice = Integer.parseInt(userInput);

        if(choice ==1 ){
            showMenu();
            userChoice();
        }
        else if (choice ==2){
            System.exit(0);
            running = false;
        }



    }

    public static void removeTask(){   //remove a task from the list

            if (savedTasks.size() > 0){
                System.out.println();
                System.out.println("Which task would you like to remove? Pick the number of the Task!");

                for(int i = 0; i < savedTasks.size(); i++) {
                    System.out.println((i + 1) + ". " + savedTasks.get(i));
                }

                userInput = scanner.nextLine();
                int choice = Integer.parseInt(userInput);

                int index = choice - 1;

                if(index >= 0 && index < savedTasks.size()) {

                    String removedTask = savedTasks.get(index);
                    savedTasks.remove(index);

                    System.out.println(removedTask + " has been removed from pending tasks successfully");
                }
                else{
                    System.out.println("Invalid task number");
                }

            }
            else{
                System.out.println("You have no pending tasks.");
            }
        }

    public static void viewTask(){     // view all pending tasks

        System.out.println("Your Saved Tasks: ");
        if (savedTasks.size() > 0){
            for(int i=0;  i < savedTasks.size(); i++){
                System.out.println((i+1) + ". " + savedTasks.get(i));
            }
        }
       else{
            System.out.println("You have no saved Tasks");
        }


        System.out.println();
        System.out.println("Anything Else?");
        System.out.println("1. Add a Task");
        System.out.println("2. Remove a Task");
        System.out.println("3. View Tasks");
        System.out.println("4. Exit");
        System.out.println("Choose an Option:");
        userChoice();

    }
    public static void Exit(){
        System.exit(0);
    }

    public static void main(String[] args){

       while(running = true){
           showMenu();
           userChoice();
       }


    }

}