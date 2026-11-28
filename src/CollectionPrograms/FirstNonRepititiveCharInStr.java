package CollectionPrograms;

import java.util.*;

public class FirstNonRepititiveCharInStr {

	public static void main(String[] args) {
		String str="AABBCDDE";

		Map<Character,Integer> map=new HashMap<>();
		for(int i=0;i<str.length();i++)
		{
			if(map.containsKey(str.charAt(i)))
			{
				map.put(str.charAt(i),map.get(str.charAt(i))+1);
			}
			else
			{
				map.put(str.charAt(i),1);
			}
		}

		System.out.println(map);

		for(int i=0;i<str.length();i++)
		{
			if(map.get(str.charAt(i))==1)
			{
				System.out.println(str.charAt(i));
				break;
			}
		}

	}

}
