package frequentlyAskedPrograms;

public class Digits {
	public static void main(String[] args) {
		int num=123;
		int cnt=0;
		while(num!=0)
		{
			num=num/10;
			cnt++;
		}
		System.out.println(cnt);
		
		int num1=12345;
		Digits d=new Digits();
		d.cntEvenOddDigits(num1);
		d.sumOfDigits(num1);
	}
	
	public void cntEvenOddDigits(int num)
	{
		int evenCnt=0;
		int oddCnt=0;
		int digit=0;
		while(num!=0)
		{
			digit=num%10;
			if(digit%2==0)
			{
				evenCnt++;
			}
			else
			{
				oddCnt++;
			}
			num=num/10;
		}
		System.out.println("even digits:"+evenCnt);
		System.out.println("even digits:"+oddCnt);
	}
	
	public void sumOfDigits(int num)
	{
		int sum=0;
		int digit=0;
		while(num!=0)
		{
			digit=num%10;
			sum=sum+digit;
			num=num/10;
		}
		System.out.println("sum of digits:"+sum);
	}
}
