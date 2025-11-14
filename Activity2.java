import java.util.Scanner;
public class Activity2{
	public static int reverse (int number){
		int digit, reversed=0;
		while (number != 0){
			digit = number%10;
			reversed = reversed*10 + digit;
			number /= 10;
}
	return reversed;
}


	public static boolean isPalindrome(int number){
		boolean flag = number == reverse(number);
		return flag;

} 

public static void main (String [] args){
	Scanner input = new Scanner (System.in);
	System.out.print("Enter a number:");
	int number = input.nextInt();

	if (isPalindrome(number)){
		System.out.println(number+" is a palindrome.");

}
	else 
		System.out.println(number+" is not a palindrome.");

	input.close();
}}