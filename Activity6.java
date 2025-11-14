import java.util.Scanner;
public class Activity6{
	public static String capitalize(String s1){
		Character.toUpperCase(s1.charAt(0));
		return s1;
}	

	public static void main(String [] args){
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a word: ");
		String s1 = input.next();
		System.out.println(capitalize(s1));		

}}
	