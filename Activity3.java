import java.util.Scanner;
public class Activity3{
	public static void displaySortedNum(double num1, double num2, double num3){
		double temp;
		System.out.println("Before method the numbers call are in order: "+num1+" "+" "+num2+" "+num3);
		if (num1>num2){
			temp = num2;
			num2=num1;
			num1=temp;

		}
		if (num2>num3){
			temp = num3;
			num3=num2;
			num2=temp;
		}
		if (num1>num2){
			temp = num2;
			num2=num1;
			num1=temp;
		}
		
		System.out.println("The numbers in increasing order are: "+num1+" "+num2+" "+num3);
}


	public static void main (String [] args){
		Scanner input = new Scanner(System.in);
		System.out.println("Enter three numbers:");
		double num1 = input.nextDouble();
		double num2 = input.nextDouble();
		double num3 = input.nextDouble();
		displaySortedNum(num1, num2, num3);


}}