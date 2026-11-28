package ClassPractice;

public class CntSpecificWord {

	public static void main(String[] args) {
		String s="addmultiplicationsubstractionadditionsub";
		String[] arr=s.split("add");
		for(int i=0;i<=arr.length-1;i++)
		{
			System.out.println(arr[i]);
		}
	}
}
