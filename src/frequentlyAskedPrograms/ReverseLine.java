package frequentlyAskedPrograms;

public class ReverseLine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="this is my interview question";
        String[] arr=str.split(" ");
        
        for(int i=arr.length-1;i>=0;i--)
        {
            System.out.print(arr[i]+" ");
        }
	}

}
