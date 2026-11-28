package ClassPractice;

public class CharCnt {

	public static void main(String[] args) {
		
		String s="Manasqa";
		String arr[]=s.split("");
		int cnt=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i].equals('a'))
			{
				cnt++;
			}
		}

	}

}
