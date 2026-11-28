package frequentlyAskedPrograms;

public class CountDigitsInNumber {

	public static void main(String[] args) {
        int number = -12345; // Example number, also works for positive numbers
        int count = 0;
        // Use the absolute value to handle negative numbers
        int tempNum = Math.abs(number); 

        // Handle the special case for 0
        if (tempNum == 0) {
            count = 1;
        } else {
            while (tempNum != 0) {
                tempNum = tempNum / 10; // Remove the last digit
                count++;                // Increment the counter
            }
        }
        
        System.out.println("The number of digits in " + number + " is: " + count);
    }
}
