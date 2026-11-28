package ClassPractice;

public class DigitDivisibleBy3 {

	public static void main(String[] args) {
		int a=123456;
		int digit=0;
		for(int i=0;i<=a;i++)
		{
			digit=a%10;
			if(digit%3==0)
			{
				System.out.println(digit);
			}
			a=a/10;
		}
	}
}
