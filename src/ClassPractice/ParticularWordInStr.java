package ClassPractice;

public class ParticularWordInStr {

	public static void main(String[] args) {
		String str="Java is amazing language";
		//o/p- Java is gnizama language
		
		String[] strarr= str.split(" ");
		
		for(String s1:strarr)	
		{
			if(s1.equals("amazing"))
			{
				for(int i=s1.length()-1;i>=0;i--)
				{
					System.out.print(s1.charAt(i));
				}
				System.out.print(" ");
			}
			else 
			{
				System.out.print(s1+" ");	
			}
		}
	}
}
