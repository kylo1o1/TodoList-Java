package todoList;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class View {

	private  final Scanner sc = new Scanner(System.in);
	
	public int showMenu() {
		
		System.out.println("\nMAIN MENU");
		System.out.println("==============");
		System.out.println("\n1. Add a task");
		System.out.println("2. Display Tasks");
		System.out.println("3. Update Task Status");
		System.out.println("4. Show progress");
		System.out.println("5. Quiet");
		
		System.out.println("\nPick an option : ");
		
		int choice =  sc.nextInt();
		sc.nextLine();
		return choice;
		
	}
	
	public String getInput(String msg) {
		
		System.out.print(msg);
		return sc.nextLine();	
	}
	
	
	 public void printMessage(String msg) {
	        System.out.println(msg);
	    }

	public String showDisplayMenu() {
        printMessage("\nView Options:");
        printMessage("1. Sort by Due Date");
        printMessage("2. Sort by Status");
        printMessage("3. Filter by Category");
        printMessage("4. Filter by Status");
        printMessage("5. Show All");

        String option = getInput("Choose option: ");
        return option;
	}
	public String showStatusMenu() {
	    printMessage("1. Not Started");
	    printMessage("2. In Progress");
	    printMessage("3. Completed");
	    
	    
	    String choice = getInput("Enter choice: ");
	    return choice;
	}
	
	 public void displayTasks(List<Task> tasks) {
		 String displayFormat = "%-4s %-25s %-35s %-15s %-12s %-15s";

		    if (tasks.size() > 0) {
		    	System.out.println(String.format(displayFormat,
		    	        "NUM", "TITLE", "DESCRIPTION", "CATEGORY", "DUE DATE", "STATUS"));
		    	System.out.println(String.format(displayFormat,
		    	        "===", "=====", "===========", "========", "=========", "======"));
		    } else {
		        System.out.println("No tasks to show");
		        return;
		    }

		    for (int i = 0; i < tasks.size(); i++) {
		        Task task = tasks.get(i);
		        System.out.println(String.format(displayFormat,
		                (i + 1),
		                task.getTitle(),
		                task.getDescription(),
		                task.getCategory(),
		                task.getDueDate(),
		                task.getStatus()
		        ));
		    }		
	 }
	 
	 public void displayCategories(List<String> categories) {
		 
		 if(categories.isEmpty()) {
			 System.out.println("No Categories found!");
		 }
		 
		 System.out.println("\nCatergories");
		 System.out.println("==============");
		 
		 for(int i =0 ; i< categories.size();i++) {
			 System.out.println(i +1 + "." + categories.get(i));
		 }
		 System.out.println();
		 
	 }
	public void displayProgress(Map<TaskStatus, Long> summary,long total) {
		
		printMessage("\n Task Progress");
		printMessage(" =================");
		printMessage("\n>>>> Total Tasks : " + total);
		printMessage("\n>>>> Completed : " + summary.getOrDefault(TaskStatus.COMPLETED, 0l) );
		printMessage("\n>>>> In Progress : " + summary.getOrDefault(TaskStatus.IN_PROGRESS, 0l) );
		printMessage("\n>>>> Not Started  : " + summary.getOrDefault(TaskStatus.NOT_STARTED, 0l) );
		
		
	}
	
}
