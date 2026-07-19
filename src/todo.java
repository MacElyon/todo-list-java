import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
public class todo {
    static ArrayList<Task> task = new ArrayList<>();
    public static Scanner scnr = new Scanner(System.in);
    public static void main(String[]args) throws FileNotFoundException, IOException{
        loadTask();
        int choice;
        
        do{
        System.out.println("What would you like to do?");
        System.out.println("1. Add task");
        System.out.println("2. Remove task");
        System.out.println("3. View tasks");
        System.out.println("4. Mark as complete");
        System.out.println("5. Exit");
        choice = scnr.nextInt();
        scnr.nextLine();
        
        switch (choice){
            case 1:
                addTask();
                break;
            case 2:
                delTask();
                break;
            case 3:
                viewTask();
                break;
            case 4:
                completeTask();
                break;
            case 5:
                System.out.println("Goodbye.");
                break;
            default:
                System.out.println("Please enter a valid number.");
            
    }
        }
        
        while(choice != 5);
        }
    
    public static void addTask() throws FileNotFoundException{
        System.out.println("Name:\n");
        String name = scnr.nextLine();
        
        System.out.println("Description:\n");
        String description = scnr.nextLine();
        
        Task t = new Task(name, description);
        task.add(t);
        saveTask(); //Saving to the file after every change
        
    }
    
    public static void delTask() throws FileNotFoundException{
        if(task.isEmpty() == true){
            System.out.println("List is already empty"); //making sure that the user is aware of what is in the list
            System.out.println("");}
        else{
            System.out.println("What task would you like to remove?\n");
            String name = scnr.nextLine();
            for(int i = 0; i < task.size(); i++){
                if((task.get(i).getName()).equalsIgnoreCase(name)){
                    System.out.println("Are you sure you want to remove this task?\nDescription: " + task.get(i).getDescription() + "\n Type \"yes\" to confirm: \n");
                    String ans = scnr.nextLine();
                    if(ans.equalsIgnoreCase("yes")){
                        task.remove(i);
                        break;
                    }
                }
                else{
                    System.out.println("Task not found, please try again.\n"); 
                    //letting the user know task does not exist or else it just runs without explanation
                }
        }
        }
        saveTask();
    }
    
    public static void viewTask(){
        if(task.isEmpty() == true)
            System.out.println("List is empty. Type \"1\" to add a new task.");
        System.out.println("");
        for(int i = 0; i < task.size(); i++){
            System.out.println(i+1 + ". " + task.get(i));
            System.out.println("");
        }
    }
    
    public static void completeTask() throws FileNotFoundException{
        System.out.println("Which task would you like to mark as complete?");
        System.out.println("");
        String name = scnr.nextLine();
        for(int i = 0; i < task.size(); i++){
                if((task.get(i).getName()).equalsIgnoreCase(name)){
                    System.out.println("Are you sure you want to mark this task as completed?\nDescription: " + task.get(i).getDescription() + "\n Type \"yes\" to confirm: ");
                    System.out.println("");
                    String ans = scnr.nextLine();
                    if(ans.equalsIgnoreCase("yes")){
                        task.get(i).markCompleted();
                        break;
                    }
                }
                else{
                    System.out.println("Task not found, please try again.");
                }
        }
        saveTask();
    }
    
    public static void saveTask() throws FileNotFoundException{
        File file  = new File("List");
        PrintWriter pw = new PrintWriter(file);
        for(int i = 0; i < task.size(); i++){
            pw.println(task.get(i).getName() + "," + task.get(i).getDescription() + "," + task.get(i).isCompleted()); 
            //getter methods make it easier to split the tasks when loading them to be used
        }
        pw.close();
    }
    
    public static void loadTask() throws FileNotFoundException, IOException{
        File file  = new File("List");
        if(!file.exists()){
            file.createNewFile(); // automatically creates a file for new user info storage
        }
        Scanner fin = new Scanner(file);
        
        while(fin.hasNextLine()){
            String myString = fin.nextLine();
            String[] parts = myString.split(",");
            Task t = new Task(parts[0], parts[1]);
            t.setCompleted(Boolean.parseBoolean(parts[2]));
            task.add(t);
            // recreates the task object to be used by splitting with commas
        }
        
        fin.close();
    }
}