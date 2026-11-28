package ClassPractice;

public class CntChars {

	public static void main(String[] args) {
		
		String str="manas";
		
		for(int i=0;i<=str.length()-1;i++)
		{
			int cnt=0;
			for(int j=0;j<=str.length()-1;j++)
			{
				if(str.charAt(i)==str.charAt(j))
				{
					cnt++;
				}
			}
			System.out.println(str.charAt(i)+":"+cnt);
		}
	}
}
