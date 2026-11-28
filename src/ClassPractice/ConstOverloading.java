package ClassPractice;

public class ConstOverloading {

	public ConstOverloading(int num1,int num2)
	{
		System.out.println(num1*num2);
	}
	
	public ConstOverloading(int num1,int num2,int num3)
	{
		System.out.println(num1*num2*num3);
	}
	
	public static void main(String[] args) {
		
		ConstOverloading c1=new ConstOverloading(10,20);
		ConstOverloading c2=new ConstOverloading(10,20,30);
	}

}
