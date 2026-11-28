package ClassPractice;

public class CntCharsNoDuplicates {

	public static void main(String[] args) {
		
		String str="manas", s2="";
		for(int i=0;i<=str.length()-1;i++)
		{
			int cnt=1;
			for(int j=i+1;j<=str.length()-1;j++)
			{
				if(str.charAt(i)==str.charAt(j))
				{
					cnt++;
				}
			}
			
			/*if(!(str.contains(str.charAt(i))))
			{
				System.out.println(str.charAt(i)+":"+cnt);
			}*/
			
			System.out.println(str.charAt(i)+":"+cnt);
		}
	}
}
