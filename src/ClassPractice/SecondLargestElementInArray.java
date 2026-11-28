package ClassPractice;

public class SecondLargestElementInArray {

	public static void main(String[] args) {
		int[] arr = {23, 67, 44, 16, 77, 53, 72, 34};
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
		System.out.println("second largest="+arr[arr.length-2]);
	}

}
