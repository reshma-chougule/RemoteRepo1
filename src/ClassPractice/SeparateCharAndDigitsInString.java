package ClassPractice;

public class SeparateCharAndDigitsInString {

	public static void main(String[] args) {
		String s="Reshma1Loves2India3",s1="",s2="";
		char[] chArr=s.toCharArray();
		
		for (int i = 0; i < chArr.length; i++) {
			if(Character.isDigit(chArr[i])){
				s1=s1+chArr[i];
			}
			else {
				s2=s2+chArr[i];
			}
			
		}
		
		System.out.println(s1);
		System.out.println(s2);
	}

}
