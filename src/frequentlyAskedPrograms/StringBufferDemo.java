package frequentlyAskedPrograms;

public class StringBufferDemo {
	
	public static void main(String[] args) {
		String s="Reshma";
		StringBuffer sb=new StringBuffer(s);
		//System.out.println(sb.reverse());
		System.out.println(sb.replace(0, 4, "Sush"));
		StringBuffer sb1=sb.reverse();
		System.out.println(sb.reverse());
		System.out.println(sb.capacity());
		System.out.println(sb.charAt(0));
		System.out.println(sb.indexOf("h"));
		System.out.println(sb.indexOf("u"));
		System.out.println(sb1);
		System.out.println(sb.equals(sb1));
	}
}
