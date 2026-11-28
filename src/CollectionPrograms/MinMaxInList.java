package CollectionPrograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class MinMaxInList {

	public static void main(String[] args) {

		ArrayList<Integer> nums = new ArrayList<>(Arrays.asList(10, 20, 5, 40));
		System.out.println("Max: " + Collections.max(nums));
		System.out.println("Min: " + Collections.min(nums));
	}
}
