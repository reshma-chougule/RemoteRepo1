package ClassPractice;

public class CharacterCount {

	public static void main(String[] args) {
		String s="madam";
		int charCnt=0;
		
		for(int i=0;i<=s.length()-1;i++)
		{
			charCnt++;
		}
		
		System.out.println(charCnt);

		
		for(int i=0;i<=s.length()-1;i++)
		{
			int cnt=0;
			for(int j=0;j<=s.length()-1;j++)
			{
				if(s.charAt(i)==s.charAt(j))
				{
					cnt++;
				}
			}
			System.out.println(s.charAt(i) + " " +cnt);
		}
		
		
		//duplicate char cnt
		//2nd duplicate char
	}

}
