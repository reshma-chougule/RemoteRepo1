package ClassPractice;

import java.util.Scanner;

public class PrimeNumbersUnder100 {

	public static void main(String[] args) {
		int num, flag=0;
		System.out.println("Enter num: ");
		Scanner sc= new Scanner(System.in);
		num=sc.nextInt();
		
		for(int i=2;i<=num-1;i++)
		{
			if(num%i==0)
			{
				flag=1;
			}
		}
		
		if(flag==1)
		{
			System.out.println("Number is not prime");
		}
		else
		{
			System.out.println("Number is prime");
		}

	}

}
