package ClassPractice;

public class SkipChar {

	public static void main(String[] args) {
		
		String s="manas qa";
		for(int i=0;i<=s.length()-1;i++) {
			if(s.charAt(i)=='a') {
				continue;
			}
			System.out.print(s.charAt(i));
		}
	}
}
