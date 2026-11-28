package ClassPractice;

class Overriding {

	public void Animal(String name) {
		System.out.println("name-"+name);
	}

}

class Subclass extends Overriding{

	public void Animal(String name) {
		
		System.out.println("name-"+name);
	}
	public static void main(String[] args) {

	}

}



