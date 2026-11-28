package CollectionPrograms;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CountElementsMap {

	public static void main(String[] args) {
		
		List<String> list=new ArrayList<>();
		
		list.add("123");
		list.add("abc");
		list.add("1234");
		list.add("abcde");
		list.add("123");
		list.add("abc");
		list.add("1234");
		list.add("abcde");
		list.add("123");
		list.add("abc");
		list.add("1234");
		list.add("abcde");
		list.add("123");
		list.add("abc");
		list.add("1234");
		list.add("abcde");
		
		System.out.println(list);
		
		
		Map<String,Integer> map=new HashMap<>();
		
		for(String ref:list)
		{
			if(map.containsKey(ref))
			{
				map.put(ref, map.get(ref)+1);
			}
			else
			{
				map.put(ref, 1);
			}
		}
		
		
		
		System.out.println(map);
	}

}
