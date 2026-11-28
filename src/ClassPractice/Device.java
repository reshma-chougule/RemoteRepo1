package ClassPractice;

public class Device {

	String name;
	String version;
	
	Device(String name, String version){
		this.name=name;
		this.version=version;
	}
	public void display() {
		System.out.println("name="+name);
		System.out.println("version="+version);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Device d= new Device("iPhone","SE");
		d.display();
	}

}
