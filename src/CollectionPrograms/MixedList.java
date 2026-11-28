package CollectionPrograms;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class MixedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Create a list with mixed values
        List<Object> mixedList = new ArrayList<>();
        mixedList.add(12);
        mixedList.add(56);
        mixedList.add(189);
        mixedList.add(31);
        mixedList.add(67);
        mixedList.add(90);
        mixedList.add(11);
        mixedList.add(12);   // duplicate
        mixedList.add(97);
        mixedList.add('a');  // character
        mixedList.add(67);   // duplicate

        // Use a LinkedHashSet to remove duplicates while preserving order
        Set<Object> uniqueSet = new LinkedHashSet<>(mixedList);

        // Create a new list to store filtered values
        List<Object> filteredList = new ArrayList<>();

        for (Object item : uniqueSet) {
            if (item instanceof Integer) {
                int num = (Integer) item;
                // Skip even numbers
                if (num % 2 != 0) {
                    filteredList.add(num);
                }
            } else {
                // Keep non-integer values (like 'a')
                filteredList.add(item);
            }
        }

        // Print the final list
        System.out.println("Filtered List: " + filteredList);
	}

}
