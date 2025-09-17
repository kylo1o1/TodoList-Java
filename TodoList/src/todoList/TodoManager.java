package todoList;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class TodoManager {

	 
	
	private Map< String, List<Task>> categories = new HashMap<>();
	
	public void addCategory(String category) {
		categories.putIfAbsent(category, new ArrayList<>());
		
	}
	public  void addToList(Task task) {
		addCategory(task.getCategory());
		categories.get(task.getCategory()).add(task);
		
	}
	
	
	
	public List<Task> getAllTasks() {
		
		return categories.values().stream().flatMap(List::stream).collect(Collectors.toList());
		
	}
	
	public List<String> showCategories(){
		
		return new ArrayList<>(categories.keySet());
		
	}
	public List<Task> filterByCategory(String category){
		return categories.getOrDefault(category, new ArrayList<>());
		
	}

	public List<Task> sortByDueDate() {
		
		return getAllTasks().stream()
				.sorted(Comparator.comparing(Task::getDueDate))
				.collect(Collectors.toList());
		
	}
	public List<Task> sortByStatus() {
		return getAllTasks().stream()
				.sorted(Comparator.comparing(Task::getStatus))
				.collect(Collectors.toList());
	}
	public List<Task> filterByStatus(TaskStatus status) {
		return getAllTasks().stream().filter(task -> task.getStatus() == status).collect(Collectors.toList());
	}
	public Map<TaskStatus, Long> getStatusSummary() {
		// TODO Auto-generated method stub
		return getAllTasks().stream()
				.collect(Collectors.groupingBy(Task::getStatus, Collectors.counting()));
	}

	
}
