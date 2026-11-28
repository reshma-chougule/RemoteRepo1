package ClassPractice;

import java.util.Scanner;

public class RevNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter number");
		num=sc.nextInt();
		int rem,sum=0;
		while(num!=0)
		{
			
			rem= num%10;
			sum= sum*10 + rem;
			num= num/10;
		}
		System.out.println(sum);
	}

}
