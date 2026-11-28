package ClassPractice;

import java.util.Scanner;

public class Swapping {

	public static void main(String[] args) {
		
		int num1, num2, temp;
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter number1");
		num1=sc.nextInt();
		System.out.println("Enter number2");
		num2=sc.nextInt();
		System.out.println("before swapping number1:"+num1);
		System.out.println("before swapping number2:"+num2);
		temp=num1;
		num1=num2;
		num2=temp;
		System.out.println("after swapping number1:"+num1);
		System.out.println("after swapping number2:"+num2);
		
		//without using 3rd var
		int num3, num4;
		System.out.println("Enter number3");
		num3=sc.nextInt();
		System.out.println("Enter number4");
		num4=sc.nextInt();
		System.out.println("before swapping number3:"+num3);
		System.out.println("before swapping number4:"+num4);
		
		num3=num3+num4;
		num4=num3-num4;
		num3=num4-num3;
	}

}
