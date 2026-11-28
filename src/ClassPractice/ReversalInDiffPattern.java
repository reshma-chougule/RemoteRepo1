package ClassPractice;

public class ReversalInDiffPattern {

	public static void main(String[] args) {
		String s="Java is a programming language";
		String[] arr=s.split(" ");

		for(String s1:arr)
		{
			for(int i=s1.length()-1;i>=0;i--)
			{
				System.out.print(s1.charAt(i));
			}
			System.out.print(" ");
		}
	}

}
