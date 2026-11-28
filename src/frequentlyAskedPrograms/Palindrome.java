package frequentlyAskedPrograms;

public class Palindrome {
	public static void main(String[] args) {
		Palindrome p=new Palindrome();
		p.palindromeNumber(111);
		p.palindromeString("madam");
	}


	public void palindromeNumber(int num)
	{
		int rev=0;
		int originalNum=num;
		while(num!=0)
		{
			rev=(rev*10)+(num%10);
			num=num/10;
		}
		
		if(originalNum==rev)
		{
			System.out.println("Number is palindrome");
		}
		else
		{
			System.out.println("Number is not palindrome");
		}
	}

	public void palindromeString(String str)
	{
		StringBuilder sb=new StringBuilder(str);
		String rev=sb.reverse().toString();
		if(str.equals(rev))
		{
			System.out.println("String is palindrome");
		}
		else
		{
			System.out.println("String is not palindrome");
		}
	}
}
