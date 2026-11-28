package ClassPractice;

import java.util.Scanner;

public class Fact {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num;
		int fact=1;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		num=sc.nextInt();
		
		for(int i=num;i>=1;i--)
		{
			fact=fact*i;
		}
		
		System.out.println("factorial="+fact);
	}

}
