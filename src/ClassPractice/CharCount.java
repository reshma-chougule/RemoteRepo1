package ClassPractice;

public class CharCount {

	public static int countCharPosition(String str, char c) {
		
		int cnt=0;
		for(int i=0;i<=str.length()-1;i++)
		{
			if(str.charAt(i)==c)
			{
				cnt++;
			}
		}
		return cnt;
	}
	
	public static void main(String[] args) {
		
		int cnt=countCharPosition("GrowSkill it", 'w');
		System.out.println(cnt);
	}

}
