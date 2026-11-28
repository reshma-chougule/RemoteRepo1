package CollectionPrograms;

import java.util.ArrayList;
import java.util.Arrays;

public class MergeTwoArrayLists {

	public static void main(String[] args) {
		ArrayList<String> list1 = new ArrayList<>(Arrays.asList("A","B"));
		ArrayList<String> list2 = new ArrayList<>(Arrays.asList("C","D"));
		list1.addAll(list2);
		System.out.println(list1);
	}
}
