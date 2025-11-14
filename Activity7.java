import java.util.Scanner;
public class Activity7{
	public static void printMatrix(int n){
		int randomNum;
		for (int i =0 ; i<n; i++){
			for (int j = 0; j<n; j++){
				randomNum= (int)(Math.random()*2);
				System.out.print(randomNum+" ");}
				System.out.println();}
}

	public static void main(String [] args){
		Scanner input = new Scanner(System.in);
		System.out.println("Enter an integer: ");
		int num = input.nextInt();
		printMatrix(num);
}}

