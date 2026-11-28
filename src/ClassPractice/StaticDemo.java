package ClassPractice;

public class StaticDemo {

	static int i=30;
	
	public void m1(int i) {
		// TODO Auto-generated method stub
		this.i=i;
		System.out.println(i);
	}
	public void m2(int i) {
		// TODO Auto-generated method stub
		this.i=i;
		System.out.println(i);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StaticDemo s=new StaticDemo();
		s.m1(10);
		s.m2(20);
		System.out.println(i);
		System.out.println(StaticDemo.i);
	}

}
