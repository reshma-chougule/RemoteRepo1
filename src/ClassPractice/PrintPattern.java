package ClassPractice;

import java.util.Iterator;

public class PrintPattern {

	public static void main(String[] args) {
		//50 45 40 30 20 15 10 5 
		
		for(int i=50;i>=5;i=i-5)
		{
			if(i==35 | i==25)
			{
				continue;
			}
			System.out.print(i + " ");
		}
	}

}
