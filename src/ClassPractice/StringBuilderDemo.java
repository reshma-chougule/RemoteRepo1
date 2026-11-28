package ClassPractice;

public class StringBuilderDemo {

	public static void main(String[] args) {
		// Create a StringBuilder
		StringBuilder sb = new StringBuilder("Hello");

		// Append text
		sb.append(" World");
		System.out.println("After append: " + sb);

		// Insert text
		sb.insert(6, "Java ");
		System.out.println("After insert: " + sb);

		// Replace text
		sb.replace(6, 10, "Awesome");
		System.out.println("After replace: " + sb);

		// Delete text
		sb.delete(6, 13); // removes "Awesome"
		System.out.println("After delete: " + sb);

		// Reverse text
		sb.reverse();
		System.out.println("After reverse: " + sb);

		System.out.println(sb.capacity());
	}

}
