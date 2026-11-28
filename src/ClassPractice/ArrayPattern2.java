package ClassPractice;

public class ArrayPattern2 {

	public static void main(String[] args) {
		
		int[] arr = {1, 0, 3, 5, 0, 0 ,8 ,0, 0};
		//{0, 0, 0, 0, 0, 1, 3, 5, 8}
		
		int[] arr1=new int[arr.length];
		int count=0;
		
		for(int i:arr)
		{
			if(i==0)
			{
				System.out.print(i + " ");
				arr1[count]=i;
				count++;
			}
		}
		
		for(int i:arr)
		{
			if(i!=0)
			{
				System.out.print(i + " ");
				arr1[count]=i;
				count++;
			}
		}
		
	}
}
