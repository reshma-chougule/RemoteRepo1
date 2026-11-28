package frequentlyAskedPrograms;

import java.util.Arrays;

public class EqualityOfArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,2,3,4,5};
		int b[]= {1,2,3,4,7};
		boolean flag=true;
		if(a.length!=b.length)
		{
			flag=false;
		}
		else if(a.length==b.length)
		{
			for(int i=0;i<=a.length-1;i++)
			{
				if(a[i]!=b[i])
				{
					flag=false;
					break;
				}
			}
		}
		
		
		if(flag==true)
		{
			System.out.println("equal");
		}
		else
		{
			System.out.println("not equal");
		}
		
		
		//another way
		boolean status=Arrays.equals(a, b);
		if(status==true)
		{
			System.out.println("equal");
		}
		else
		{
			System.out.println("not equal");
		}
		
	}

}
