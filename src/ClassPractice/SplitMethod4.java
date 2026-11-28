package ClassPractice;

public class SplitMethod4 {

	public static void main(String[] args) {
		
		String s = "Manas Java and Selenium Classes abc GSIT xyz";
		String[] arr = s.split("");

 

		for (int i = arr.length-1; i > 0; i--) {

			System.out.print(arr[i] + "");

		}
		System.out.println("\n"+s);

	}

}
