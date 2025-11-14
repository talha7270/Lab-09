import java.util.Scanner;
public class Activity1{
	public static int sumDigits(long n){
		int sum=0;
		while (n!=0){
		sum +=(int) n % 10;
		n/=10;
	}
		return sum;
}
	public static void reverse(int number){
		int reversed=0, digit;
		System.out.print(number+" reversed is ");
		while(number!=0){
			digit = number % 10;
			number = number/10;
			reversed = reversed*10 + digit;
		}
		
		System.out.print(reversed);
}	
	public static void main (String [] args){
		Scanner input = new Scanner (System.in);

		  System.out.println("Enter a digit:");
		  int number = input.nextInt();
		  System.out.println("The sum of the digits of number "+number+" is "+sumDigits(number));
		  reverse(3456);

}
}