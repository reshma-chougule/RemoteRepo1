package ClassPractice;

public class CountCnsecutiveNumbers {

	public static void main(String[] args) {
		//arr[]= {2, 3, 1, 3, 3, 6, 6, 6, 1, 9, 9, 3, 2, 9};
		/*O/P-
		 * 3:2
		 * 6:3
		 * 9:2
		 * */
		
		int arr[]= {2, 3, 1, 3, 3, 6, 6, 6, 1, 9, 9, 3, 2, 9};
		int cnt=1;
		for(int i=0;i<arr.length-1;i++) {
			int j=i+1;
			if(arr[i]==arr[j])
			{
				cnt++;
			}
			else 
			{
				if(cnt>1)
				{
					System.out.println(arr[i]+":"+cnt);
					cnt=1;
				}
			}
		}
	}
}
