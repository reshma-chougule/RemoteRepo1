package ClassPractice;

public class InitializationBlock {
	
	String name;
	String version;
	
	{
		this.name="iPhone";
		this.version="SE";
	}
	public void display() {
		System.out.println("name="+name);
		System.out.println("version="+version);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InitializationBlock i= new InitializationBlock();
		i.display();
	}

}
