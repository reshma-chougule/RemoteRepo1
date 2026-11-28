package ClassPractice;

public class StringCharReplace {

	public static void main(String[] args) {
		String s="Reshma Chougule";
		String resultString=s.replace('a', '!').replace('e', '@').replace('i', '#').replace('o', '$').replace('u', '%');
		
		System.out.println(resultString);
	}
}
