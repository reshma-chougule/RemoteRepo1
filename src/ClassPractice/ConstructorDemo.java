package ClassPractice;

class Parent{
	int a=10;
	public void parentClassMethod(){
		System.out.println("a:"+a);
	}
}
class Child extends Parent{
	int b=20;
	public void childClassMethod(){
		System.out.println("b:"+b);
		System.out.println("a:"+super.a);
	}
}
public class ConstructorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Parent p=new Parent();
		p.parentClassMethod();
		Child c= new Child();
		c.childClassMethod();
	}

}
