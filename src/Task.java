public class Task {
    private String name;
    private String description;
    private boolean completed;
    
    public Task(String name, String description){
        this.name = name;
        this.description = description;
        this.completed = false;
    }
    
    public void setCompleted(boolean completed){
        this.completed = completed;
    }
    
    public void markCompleted(){
        this.completed = true;
    }
    
    public void setName(String name){
        this.name = name;
    }
    public void setDescription(String description){
        this.description = description;
    }
    
     public String getName(){
        return name;
    }
    public String getDescription(){
        return description;
    }
    
    public Boolean isCompleted(){
        return completed;
            
    }
    
    
    
    @Override
    public String toString(){
        if(completed)
            return "Name: " + name + "\nDescription: " + description + "\nStatus: Completed";
        else
            return "Name: " + name + "\nDescription: " + description + "\nStatus: Incomplete";
    }
}