package todoList;

import java.time.LocalDate;
import java.util.List;

public class Test {
	 public static List<Task> getSampleTasks() {
	        return List.of(
	            new Task("Buy Milk", "2 liters of skimmed milk", "Groceries", LocalDate.of(2025, 9, 20)),
	            new Task("Pay Electricity Bill", "Pay before 5th of the month", "Bills", LocalDate.of(2025, 9, 5)),
	            new Task("Finish Project Report", "Write and submit final project report", "Work", LocalDate.of(2025, 9, 25)),
	            new Task("Call Mom", "Weekly call with mom", "Personal", LocalDate.of(2025, 9, 18)),
	            new Task("Book Doctor Appointment", "Annual health check-up", "Health", LocalDate.of(2025, 9, 22)),
	            new Task("Renew Car Insurance", "Renewal before expiry", "Bills", LocalDate.of(2025, 9, 30))
	        );
	    }
}
