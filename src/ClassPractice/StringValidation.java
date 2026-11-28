package ClassPractice;

public class StringValidation {

	public static void main(String[] args) {
		
		String a= "abcdef";
		String b= "xyz1234";
		String c= " abcxy ";
		char[] d= {'a','b'};
		String s=new String(d);
		System.out.println(s);
		
		if(1+1+1+1+1==5)
		{
			System.out.println("rr");
		}

		//25s
		
		//1. Verify length of the A variable should be greater than length of the C variable and should be less than length of the  B variable.
		//2. A variable should not be same as B variable and C variable
		//3. C variable should be same as A variable irrespective of the case.
		//4. A variable should contains “cd” and should not contains “xy”
		//5. Convert B variable into uppercase and verify it should contains “Z” & should not contains “z”
		
		System.out.println(a.length()>c.length() && a.length()<b.length());
		System.out.println((!a.equalsIgnoreCase(b)) && (!a.equalsIgnoreCase(c)));
		System.out.println(c.equalsIgnoreCase(a));
		System.out.println((a.contains("ab")) && (a.contains("xy")));
		System.out.println(b.toUpperCase().contains("Z"));
		System.out.println(b.toUpperCase().contains("z"));
		
		System.out.println(c.trim());
		System.out.println(c.replace("a", "A"));
	}			
}
