import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
public class ToDoListApp {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		ArrayList<String> tasks = new ArrayList<>();
		ArrayList<Boolean> taskDone = new ArrayList<>();
		ArrayList<String> taskPriority = new ArrayList<>(); 
		ArrayList<String> taskCategory = new ArrayList<>();
		loadFromFile(tasks, taskDone, taskPriority, taskCategory);
		System.out.println("Welcome to To-do-List");
		System.out.println("Loaded " + tasks.size() + " tasks from file!");
        
		boolean running = true;
		
		while(running) {
			System.out.println("=== To-Do-List ===");
			System.out.println("1. Add task");
			System.out.println("2. View task");
			System.out.println("3. Mark done");
			System.out.println("4. Delete task");
			System.out.println("5. Exit");
			System.out.println("choose from (1-5):");
			
			int choice = scanner.nextInt();
			scanner.nextLine();
			
			switch(choice) {
			case 1:
				System.out.print("Enter task:");
				String newTask = scanner.nextLine();
				
				System.out.print("Priority (HIGH/MEDIUM/LOW): ");
			    String priority = scanner.nextLine().toUpperCase();
			    
			    System.out.print("Category (WORK/STUDY/PERSONAL/SHOPPING): ");
			    String category = scanner.nextLine().toUpperCase();
			    
				tasks.add(newTask);
				taskDone.add(false);
				taskPriority.add(priority);
				taskCategory.add(category);
				
				System.out.println("Added: " + newTask + " [" + priority + " - " + category + "]");
				break;
				
			case 2:
				System.out.println("Your Tasks:");
				if(tasks.isEmpty()) {
					System.out.println("No tasks yet. Add some.");
				}
				else {
					for(int i = 0; i < tasks.size(); i++) {
						String status = taskDone.get(i) ? "[✓]" : "[ ]";
						String taskPriorityValue = taskPriority.get(i);
						String cat = taskCategory.get(i);
						String priorityEmoji = "";
			            if(taskPriorityValue.equals("HIGH")) priorityEmoji = "🔴 ";
			            else if(taskPriorityValue.equals("MEDIUM")) priorityEmoji = "🟡 ";
			            else priorityEmoji = "🟢 ";

			            System.out.println((i + 1) + ". " + status + " " + priorityEmoji + 
	            "[" + cat + "] " + tasks.get(i));
					}
				}
				break;
				
			case 3:
				if(tasks.isEmpty()) {
					System.out.println("No task to mark");
					break;
					
				}
				System.out.print("which task number is done? (1-" + tasks.size() + "): ");
				int doneIndex = scanner.nextInt() - 1;
				scanner.nextLine();
				if(doneIndex >= 0 && doneIndex < tasks.size()) {
					taskDone.set(doneIndex, true);
					System.out.println("Marked as Done.");
				}
				else {
					System.out.println("Invalid task number.");
				}
				break;
				
			case 4:
				if (tasks.isEmpty()) {
					System.out.println("No tasks to delete.");
					break;
				}
					System.out.print("Which task to delete? (1-" + tasks.size() + "): ");
					int delIndex = scanner.nextInt() - 1;
					scanner.nextLine();
					if(delIndex >= 0 && delIndex < tasks.size()) {
						String removed = tasks.remove(delIndex);
						taskDone.remove(delIndex);
						taskPriority.remove(delIndex);
						taskCategory.remove(delIndex);
						System.out.println("Deleted: "+ removed);
						
					}
					else {
						System.out.println("Invalid task number.");
					}
						break;
								
					case 5:
					running = false;
					System.out.println("Have a nice day.");
break;

default:
	System.out.println("Invalid choice, please enter (1-5)");
			}
			if (choice != 5 && choice >= 1 && choice <= 4) {
				System.out.println("Do you want to do anything else? (yes/no): ");
				String continueChoice = scanner.nextLine().toLowerCase();
						if(continueChoice.equals("no") || continueChoice.equals("n")) {
							saveToFile(tasks, taskDone, taskPriority, taskCategory);
				running = false;
				System.out.println("Goodbye your tasks are saved.");
						}
			}
		
		}
			scanner.close();
	}
	
	public static void saveToFile(ArrayList<String> tasks, 
	                             ArrayList<Boolean> taskDone,
	                             ArrayList<String> taskPriority,
	                             ArrayList<String> taskCategory) {
	    try {
	        PrintWriter writer = new PrintWriter("tasks.txt");
	        
	        
	        for(int i = 0; i < tasks.size(); i++) {
	            writer.println(tasks.get(i) + "|" + 
	                          taskDone.get(i) + "|" + 
	                          taskPriority.get(i) + "|" + 
	                          taskCategory.get(i));
	        }
	        
	        writer.close();
	        System.out.println(" Tasks saved to file!");
	    } catch (IOException e) {
	        System.out.println(" Error saving tasks: " + e.getMessage());
	    }
	}
	    public static void loadFromFile(ArrayList<String> tasks,
                ArrayList<Boolean> taskDone,
                ArrayList<String> taskPriority,
                ArrayList<String> taskCategory) {
try {
BufferedReader reader = new BufferedReader(new FileReader("tasks.txt"));
String line;

while((line = reader.readLine()) != null) {
String[] parts = line.split("\\|");
if(parts.length == 4) {
 tasks.add(parts[0]);
 taskDone.add(Boolean.parseBoolean(parts[1]));
 taskPriority.add(parts[2]);
 taskCategory.add(parts[3]);
}
}

reader.close();
} catch (FileNotFoundException e) {
    System.out.println("Starting fresh - no saved tasks found.");
} catch (IOException e) {
    System.out.println("Error reading file: " + e.getMessage());
}
}  
}  