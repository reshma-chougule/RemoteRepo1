package ClassPractice;

public class MethodChainingExample {

	private String name;
	private int age;
	private String course;

	// Method to set name
	public MethodChainingExample setName(String name) {
		this.name = name;
		return this; // return current object
	}

	// Method to set age
	public MethodChainingExample setAge(int age) {
		this.age = age;
		return this;
	}

	// Method to set course
	public MethodChainingExample setCourse(String course) {
		this.course = course;
		return this;
	}

	// Method to display details
	public void display() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Course: " + course);
	}

public static void main(String[] args) {
	// Method chaining in action
	MethodChainingExample m = new MethodChainingExample()
			.setName("Alice")
			.setAge(22)
			.setCourse("Computer Science");

	m.display();
}
}
