package ClassPractice;

public class ArrayPattern1 {

	public static void main(String[] args) {
		int[] arr= {4,1,5,0,3}; //o/p 9 12 8 13 10 Sum of remaining numbers
		
		for(int i=0;i<=arr.length-1;i++)
		{
			int Sum=0;
			for(int j=0;j<=arr.length-1;j++)
			{
				if(i!=j)	
					Sum=Sum+arr[j];
			}
			System.out.print(Sum+" ");
		}
		
		//OR
		System.out.println("");
		int Sum=0;
		for(int i=0;i<=arr.length-1;i++)
		{
			Sum=Sum+arr[i];
		}
		
		for(int i=0;i<=arr.length-1;i++)
		{
			System.out.print(Sum-arr[i] + " ");
		}
		
	}

}
