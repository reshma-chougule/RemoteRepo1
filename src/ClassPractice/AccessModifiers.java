package ClassPractice;

public class AccessModifiers {

	int num=21;
	public void variableDemo() {
		System.out.println(num);
	}
	public static void main(String[] args) {
	
		AccessModifiers a= new AccessModifiers();
		System.out.println(a.num);
		a.variableDemo();
	}
}
