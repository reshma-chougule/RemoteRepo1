package ClassPractice;

public class ArraySumOfPair {

	public static void main(String[] args) {
		
		int[] arr= {4,5,7,11,9,13,8,12};
		pair(arr, 20);
	}
	public static void pair(int[] arr,int num) {
		
		for(int i=0;i<=arr.length-1;i++)
		{
			for(int j=i+1;j<=arr.length-1;j++)
			{
				if((arr[i]+arr[j])==num)
				{
					System.out.print(arr[i]+" ");
					System.out.print(arr[j]);
					System.out.println();
				}
			}
		}
	}
}
