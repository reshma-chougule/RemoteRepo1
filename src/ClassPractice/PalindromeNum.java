package ClassPractice;

import java.util.Scanner;

public class PalindromeNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter number");
		num=sc.nextInt();
		int originalnum=num;
		int rem,sum=0,digits=0;
		while(num!=0)
		{
			
			rem= num%10;
			digits=digits+rem;
			sum= sum*10 + rem;
			num= num/10;
		}
		System.out.println(sum);
		System.out.println(digits);
		if(originalnum==sum)
		{
			System.out.println("Num is palindrome");
		}
		else
		{
			System.out.println("Num is not palindrome");
		}
	}

}
