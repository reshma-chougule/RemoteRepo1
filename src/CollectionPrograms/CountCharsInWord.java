package CollectionPrograms;

import java.util.HashMap;
import java.util.Map;

public class CountCharsInWord {

	public static void main(String[] args) {
		String s="Reshma Chougule";
		char[] arr=s.toCharArray();
		Map<Character,Integer> map=new HashMap<>();
		for(char c:arr)
		{
			if(!map.containsKey(c)){
				map.put(c, 1);
			}
			else {
				map.put(c, map.get(c)+1);
			}
		}
		System.out.println(map);
	}

}
