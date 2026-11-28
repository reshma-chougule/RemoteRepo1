package ClassPractice;

public class ReplaceChar {

	public static void main(String[] args) {
		//tomorrow=> t$m$rr$w
		//tomorrow=> t$m$$rr$$$w

		String s="tomorrow";
		String s1=s.replace('o','$');
		System.out.println(s1);
		String output="";

		int cnt=0;
		for (int i=0;i<=s.length()-1;i++) {

			if(s.charAt(i)=='o')
			{
				cnt++;
				for(int j=0;j<cnt;j++)
				{
					output=output+'$';
				}
			}
			else {
				output=output+s.charAt(i);
			}
		}
		
		System.out.println(output);
	}
}
