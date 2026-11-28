package frequentlyAskedPrograms;

public class FindingMinMaxNumbersInArray {
	
	public static void main(String[] args) {
		int a[]= {200, 1000, 700, 100, 800};
		int min=a[0], max=a[0];
		
		for(int i=0;i<=a.length-1;i++)
		{
			if(a[i]<min)
			{
				min=a[i];
			}
		}
		System.out.println("min:"+min);
		
		for(int i=0;i<=a.length-1;i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println("max:"+max);
	}
}
