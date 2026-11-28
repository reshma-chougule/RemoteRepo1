package ClassPractice;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num=0;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter number");
		num=sc.nextInt();
		int rem, SumDigits=0;
		while(num!=0)
		{
			
			rem= num%10;
			SumDigits=SumDigits+ (rem*rem*rem);
			num= num/10;
		}
		System.out.println(SumDigits);
	}

}
