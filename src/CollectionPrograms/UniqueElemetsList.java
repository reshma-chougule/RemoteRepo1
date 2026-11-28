package CollectionPrograms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UniqueElemetsList {

	public static void main(String[] args) {
		List<Object> list=new ArrayList<>();

		list.add(123);
		list.add("abc");
		list.add(1234);
		list.add("abcde");
		list.add(123);
		list.add("abc");
		list.add(1234);
		list.add("abcde");

		System.out.println(list);
		
		Set s=new HashSet();
		for(Object ref:list)
		{
			s.add(ref);
		}

		System.out.println(s);
		
		for(Object ref:s)
		{
			if(ref instanceof Integer)
			{
				System.out.println(ref);
				break;
			}
		}
	}

}
