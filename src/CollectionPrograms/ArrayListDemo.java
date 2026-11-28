package CollectionPrograms;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		List list=new ArrayList();
		
		list.add(123);
		list.add("abc");
		list.add(1234);
		list.add("abcde");
		list.add("Banana");
		list.add("Apple");
		
		System.out.println(list);
		
		if(list.contains("Banana")) {
		    System.out.println("Found Banana!");
		}
	
		list.remove(1); // remove by index
		list.remove("Apple"); // remove by value
		
		System.out.println(list);
	}

}
