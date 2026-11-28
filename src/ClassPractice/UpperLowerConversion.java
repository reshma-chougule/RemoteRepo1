package ClassPractice;

public class UpperLowerConversion {

	public static void main(String[] args) {
		String s="ManAs Qa";
		char[] s1=s.toCharArray();
		String result="";
		for(char ch:s1)
		{
			if(Character.isUpperCase(ch))
			{
				result=result+ Character.toLowerCase(ch);
			}
			else if(Character.isLowerCase(ch))
			{
				result=result+ Character.toUpperCase(ch);
			}
			else {
				result=result+ ch;
			}
		}
		System.out.println(result);
	}

}
