package ClassPractice;

public class Overloading {
	
	public int add(int a, int b)
	{
		int sum=a+b;
		return sum;
	}
	public double add(double d, double e, double f)
	{
		double sum=d+e+f;
		return sum;
	}
	public double add(double a, double b, double c,double d)
	{
		double sum=a+b+c+d;
		return sum;
	}
	
	public static void main(String[] args) {
		Overloading o=new Overloading();
		System.out.println(o.add(10, 20));
		System.out.println(o.add(1.3, 2.3, 3.3));
		System.out.println(o.add(10.23, 20.35, 30.35,40.45));
	}
}

