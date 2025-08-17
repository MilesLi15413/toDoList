import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;



public class Function {
    private ArrayList<String> tasks = new ArrayList<>();
    private Scanner prompt = new Scanner(System.in);
    private String day;

    public Function(String day){
        this.day = day;
    }


   public void Input(){
        System.out.println("input your tasks for " + day + " type 'end' to finish ");
        while(true){
           String line = prompt.nextLine();
            if(line.equalsIgnoreCase("end")){
                display();
                break;
            }
            tasks.add(line);
        }
    }

    public void Selection(){
        System.out.println("Type '1' to continue, '2' to remove from list");

        Scanner prompt = new Scanner(System.in);
        String Line = prompt.nextLine();
        if(Line.equals("1")){
            Input();
        }else if(Line.equals("2")){
            Removal();
        }
    }

    public void Removal() {
        if (tasks.isEmpty()) {
            System.out.println("There are no more tasks to do.");
            return;
        }
        while (true) {
            display();  // show current list
            System.out.println("Select the task number to remove:" +  " type 'end' to finish ");
            String input = prompt.nextLine();
            if (input.equalsIgnoreCase("end")) {

                break;
            }

            try {
                int index = Integer.parseInt(input);

                if (index >= 1 && index <= tasks.size()) {
                    String removedTask = tasks.remove(index - 1);  // 0-based index
                    System.out.println("Task '" + removedTask + "' removed!");
                } else {
                    System.out.println("Invalid selection. Please choose a number between 1 and " + tasks.size());
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    public void display(){
    System.out.println("Your to do List: ");
    for(int i = 0; i < tasks.size(); i++){
        System.out.println((i+1) + ": " + tasks.get(i));
    }
}

public ArrayList<String> getTasks(){
        return tasks;
}
    public void setTasks(ArrayList<String> tasks) {
        this.tasks = tasks;
    }

}
