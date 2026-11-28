package CollectionPrograms;

import java.util.HashMap;
import java.util.Map;

public class MapDemo {

	public static void main(String[] args) {
		//Key-value pair
		Map<Integer,String> hm=new HashMap<Integer,String>(); 
		hm.put(2, "Two");
		hm.put(1, "One");
		hm.put(1, "One");
		hm.put(5, "null");
		hm.put(4, "Four");
		hm.put(3, "Three");
		
		System.out.println(hm);
		
		Map<Integer,String> tm=new HashMap<Integer,String>(); 
		tm.put(1, "One");
		tm.put(1, "One");
		tm.put(5, "null");
		tm.put(4, "Four");
		tm.put(3, "Three");
		tm.put(2, "Two");
		
		System.out.println(tm);
	}

}
