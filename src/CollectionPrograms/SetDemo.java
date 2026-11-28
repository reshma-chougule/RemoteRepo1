package CollectionPrograms;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {

	public static void main(String[] args) {
		//No Duplicates
		
		Set<Integer> hs=new HashSet<Integer>(); //random order
		hs.add(12);
		hs.add(12);
		hs.add(123);
		hs.add(123);
		hs.add(1234);
		hs.add(1234);
		hs.add(12345);
		hs.add(12345);
		System.out.println(hs);
		
		Set<Integer> ts=new TreeSet<Integer>(); //sorted order 
		ts.add(12);
		ts.add(12);
		ts.add(12345);
		ts.add(123);
		ts.add(123);
		ts.add(1234);
		ts.add(1234);
		ts.add(12345);
		System.out.println(ts);
		
		Set<Integer> lhs=new LinkedHashSet<Integer>(); //insertion order
		lhs.add(12);
		lhs.add(12);
		lhs.add(1234);
		lhs.add(12345);
		lhs.add(123);
		lhs.add(123);
		lhs.add(1234);
		lhs.add(12345);
		System.out.println(lhs);
	}

}
