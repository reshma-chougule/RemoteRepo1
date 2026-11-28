package ClassPractice;

import java.util.Scanner;

public class FibonaciiSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number");
		int num=sc.nextInt();
		
		int n1=0,n2=1,n3=0, i=0;
		System.out.print(n1+" " + n2 + " ");
		while(i<=num)
		{
			n3=n1+n2;
			System.out.print(n3 + " ");
			n1=n2;
			n2=n3;
			i++;
		}
		
	}

}
