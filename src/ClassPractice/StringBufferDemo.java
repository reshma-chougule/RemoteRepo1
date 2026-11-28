package ClassPractice;

public class StringBufferDemo {

	public static void main(String[] args) {
		String s="Java is a programmingLanguage";

		StringBuffer sb = new StringBuffer(s);

		// Append text
		sb.append(" World");
		System.out.println("After append: " + sb);

		// Insert text
		sb.insert(6, "Java ");
		System.out.println("After insert: " + sb);

		// Delete text
		sb.delete(6, 11); // removes "Java "
		System.out.println("After delete: " + sb);

		// Reverse text
		sb.reverse();
		System.out.println("After reverse: " + sb);

		// Capacity
		System.out.println("Capacity: " + sb.capacity());

	}

}
