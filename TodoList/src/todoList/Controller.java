package todoList;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;


public class Controller {

	private final TodoManager manager;
	private final View view;
	public Controller(TodoManager manager, View view) {
		// TODO Auto-generated constructor stub
		this.manager = manager;
		this.view = view;
		
	}
	public void run() {
		
		boolean running  = true;
		
		while(running) {
			int choice = view.showMenu();
			switch (choice) {
			case 1 -> addTask();
			case 2 -> viewTasks();
			case 3 -> updateTaskStatus();
			case 4 -> showProgress();
			case 5 -> {
				System.out.println("GoodBye!");
				running = false;
				break;
			}

			default -> view.printMessage("Invalid choice!");
			}
		}
		
	}
	
	private void addTask() {
		view.printMessage("\nPlease enter the Following details to add a task : ");
		String title = view.getInput(">>>> Title: ");
		String description = view.getInput(">>>> Description : ");
		String dueStr = view.getInput(">>>> Due Date (yyyy-mm-dd) :");
		LocalDate dueDate = LocalDate.parse(dueStr);
		String category = view.getInput(">>>> Category : ");

		
		Task task = new Task(title, description, category, dueDate);
		manager.addToList(task);
		view.printMessage(">>>> Task is Added successfully !");
	}
	
	private void viewTasks() {
		
		List<Task> tasks = manager.getAllTasks();
		
		if(tasks.isEmpty()) {
			view.printMessage("No task(s) to show");
			return;
		}
		
        List<Task> editedTasks;

        String option = view.showDisplayMenu();
        switch (option) {
            case "1" -> editedTasks = manager.sortByDueDate();
            case "2" -> editedTasks = manager.sortByStatus();
            case "3" -> {
            	List<String> categories = manager.showCategories();
            	view.displayCategories(categories);
                String category = view.getInput("Enter category: ");
                editedTasks = manager.filterByCategory(category);
            }
            case "4" -> {
            	view.printMessage("Choose status to filter:");
                view.showStatusMenu();

                String choice = view.getInput("Enter choice: ");
                TaskStatus status;

                switch (choice) {
                    case "1": status = TaskStatus.NOT_STARTED; break;
                    case "2": status = TaskStatus.IN_PROGRESS; break;
                    case "3": status = TaskStatus.COMPLETED; break;
                    default: 
                        view.printMessage("Invalid choice!");
                        return;
                }
                editedTasks = manager.filterByStatus(status);
            }
            case "5" -> editedTasks = manager.getAllTasks();
            
            default -> {
                view.printMessage("Invalid choice. Showing all tasks.");
                editedTasks = manager.getAllTasks();
            }
        }

        view.displayTasks(editedTasks);
	}
	
	private void updateTaskStatus() {
		List<Task> tasks= manager.getAllTasks();
		view.displayTasks(tasks);
		if(tasks.isEmpty()) {
			return;
		}
		String numStr = view.getInput("Enter task number to update: " );
		int num = Integer.parseInt(numStr)-1;
		
			if(num < 0 || num>= tasks.size()) {
				view.printMessage("Invalid Task Size");
				return;
			}
		Task task = tasks.get(num);
		
		view.printMessage("Choose new status:");
		String choice = view.showStatusMenu();
	    switch (choice) {
	        case "1": task.setStatus(TaskStatus.NOT_STARTED); break;
	        case "2": task.setStatus(TaskStatus.IN_PROGRESS); break;
	        case "3": task.setStatus(TaskStatus.COMPLETED); break;
	        default:  view.printMessage("Invalid choice!"); return;
	    }

	    view.printMessage(">>>>>Task status updated!");
	}
	
	private void showProgress() {
		Map<TaskStatus,Long > summary = manager.getStatusSummary();
		long total = manager.getAllTasks().size();
		view.displayProgress(summary,total);
	}
	
}
