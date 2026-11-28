package ClassPractice;

class Parent1{
	Parent1(){
		System.out.println("parent class constructor");
	}
}
class Child1 extends Parent{
	Child1(){
		super();
		System.out.println("child class constructor");
	}
}
public class SuperDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child1 c= new Child1();
	}

}
