package CollectionPrograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class SortArrayList {

	public static void main(String[] args) {
		
		ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(77,8,0,1,2,2,3,4,4,5));
		System.out.println(numbers);
		Collections.sort(numbers); // Ascending
		System.out.println(numbers);
		
		Collections.reverse(numbers);
		System.out.println("Reversed: " + numbers);
		
		//OR
		//Collections.sort(numbers, Collections.reverseOrder()); // Descending
		//System.out.println(numbers);
		
		
	}

}
