package ClassPractice;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateChars {

	public static void main(String[] args) {
		
		String s="manas"; //op- mans
		String[] arr=s.split("");
		
		Set<String> strSet=new HashSet<String>();
		for(String c:arr)
		{
			strSet.add(c);
		}
		for(String c:strSet)
		{
			System.out.print(c);
		}
	}
}
