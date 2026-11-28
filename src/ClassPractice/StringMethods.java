package ClassPractice;

public class StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s1="Manas QA";
		String s2="Java m";

		if(s1.startsWith("M") && s2.endsWith("M"))
		{
			System.out.println("Correct");
		}
		else
		{
			System.out.println("InCorrect");
		}

		System.out.println(s2.toLowerCase());
		System.out.println(s1.toUpperCase());

		System.out.println(s1.equals(s2));
		System.out.println(s1.equalsIgnoreCase(s2));

		System.out.println(s1.charAt(0));
		System.out.println(s1.indexOf("a"));

		System.out.println("Hello".substring(1,4));
		System.out.println("abc".compareTo("abd"));

		System.out.println("Hello".concat(" World"));
		System.out.println("Hello".concat(" World"));


		System.out.println("Hello".startsWith("He")); 
		System.out.println("Hello".endsWith("lo"));
		
		System.out.println(" Hello ".trim());
		System.out.println("".isEmpty());
		System.out.println(String.valueOf(123));
	}

}
