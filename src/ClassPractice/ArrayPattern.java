package ClassPractice;

public class ArrayPattern {

	public static void main(String[] args) {
		int[] arr= {4,1,5,9,3}; //print 2 4 5 6 10 (sort & add 1)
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
		for(int i=0;i<=arr.length-1;i++)
		{
			System.out.print(arr[i]+1 +" ");
		}
		
	}

}