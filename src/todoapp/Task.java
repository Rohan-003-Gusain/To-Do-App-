package todoapp;

public class Task {
	private String task;

	public String getName() {
		return task;
	}

	public void setName(String name) {
		this.task = name;
	}

	public Task(String name) {
		super();
		this.task = name;
	}

	@Override
	public String toString() {
		return task;
	}
	
	
}
