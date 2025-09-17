package todoList;

public class App {

	public static void main(String[] args) {
		TodoManager manager = new TodoManager();
		View view = new View();
		Controller controller = new Controller(manager, view);
		
		Test.getSampleTasks().forEach(manager::addToList);
		
		controller.run();
	}
	
}
