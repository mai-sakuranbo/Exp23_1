
public class Task {
	
	String title;
	String dueDate;
	int priority;
	
	Task(String title,String dueDate,int priority){
		this.title = title;
		this.dueDate = dueDate;
		this.priority = priority;
	}
	
	void showInfo() {
		System.out.println(title+"は期限："+dueDate+",優先度："+priority);
	}
	
	
	
}
