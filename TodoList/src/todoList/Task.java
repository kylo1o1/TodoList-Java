package todoList;

import java.time.LocalDate;

public class Task {

	private String title;
	private String description;
	private String category;
	private TaskStatus status;
	private LocalDate dueDate;
	
	
	public Task(String title, String description, String category, LocalDate dueDate) {
		// TODO Auto-generated constructor stub
		this.title  = title;
		this.description = description;
		this.category = category;
		this.status = TaskStatus.NOT_STARTED;
		this.dueDate = dueDate;
	}
	
	public String getTitle() {
		return title;
	}
	public String getDescription() {
		return description;
	}
	public String getCategory() {
		return category;
	}
	public TaskStatus getStatus() {
		return status;
	}
	public LocalDate getDueDate() {
		return dueDate;
	}
	
	public void setStatus(TaskStatus status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "\nTitle     : " + title +
		           "\nDescription: " + description +
		           "\nCategory  : " + category +
		           "\nStatus    : " + status +
		           "\nDue Date  : " + dueDate +
		           "\n";
		
	}
	
}
