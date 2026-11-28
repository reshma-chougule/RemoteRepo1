package frequentlyAskedPrograms;

public class ReverseNumber {
	
	public static void main(String[] args) {
		
		int num=12345;
		int rev=0;
		while(num!=0)
		{
			rev=(rev*10)+(num%10);
			num=num/10;
		}
		System.out.println(rev);
		
		//using StringBuffer
		int num1=123456;
		int rev1=0;
		StringBuffer sb=new StringBuffer(String.valueOf(num1));
		sb.reverse();
		rev1=Integer.parseInt(sb.toString());
		System.out.println(rev1);
		
		//using StringBuilder
		int num2=1234567;
		int rev2=0;
		StringBuilder sb2=new StringBuilder(String.valueOf(num2));
		sb2.reverse();
		rev2=Integer.parseInt(sb2.toString());
		System.out.println(rev2);
	}
}
