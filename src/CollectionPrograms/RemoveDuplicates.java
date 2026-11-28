package CollectionPrograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {

	public static void main(String[] args) {
		ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1,2,2,3,4,4,5));
		Set<Integer> set = new LinkedHashSet<>(numbers);
		ArrayList<Integer> uniqueList = new ArrayList<>(set);
		System.out.println(uniqueList);
	}
}
