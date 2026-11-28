package ClassPractice;

import java.util.Scanner;

public class ArrayDemo {

	public static void main(String[] args) {
		
		int[] arr = {12, 45, 11, 42, 23};
		int temp=0;
		for(int i=0;i<=arr.length-1;i++)
		{
			for(int j=i+1;j<=arr.length-1;j++)
			{
				if(arr[i]>arr[j])
				{
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		for(int i:arr)
		{
			System.out.println(i);		
		}
		
		
		
		/*int[] arr = {2, 4, 1, 5, 2, 1};
		int mul=1;
		for(int i:arr)
		{
			mul=mul*i;		
		}
		System.out.println("multiplication="+mul);*/
		
		/*int arr[]= {44, 32, 67, 88, 54, 30, 40};
		int sum=0,avg=0;
		for(int i:arr)
		{
			sum=sum+i;		
		}
		avg=sum/arr.length-1;
		System.out.println("sum="+sum);
		System.out.println("avg="+avg);*/
		
		/*int[] arr = {34, 32, 27, 28, 34, 40, 30, 66, 54};
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number");
		int num = sc.nextInt();
		int flag=0;
		for(int i:arr)
		{
			if(i==num)
			{
				flag++;
			}
			else 
			{
				flag=0;
			}
		}
		if(flag==12)
		{
			System.out.println("Number is present");
		}
		else 
		{
			System.out.println("Number is not present");
		}
		
		String[] strarr= {"nupur","vignesh","anand","anusha","mansi","balaji"};
		for(String i:strarr)
		{
			System.out.println(i);
		}*/
	}

}
