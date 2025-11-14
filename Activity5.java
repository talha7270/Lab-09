import java.util.Scanner;
public class Activity5{
	public static int countLetters (String s){
		int count=0;
		for (int i=0;i<s.length(); i++){
			if (Character.isLetter(s.charAt(i)))
			count++;
		}
		return count;
}
	public static void main(String [] args){
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String s1 = input.nextLine();
		System.out.println("The given string has "+countLetters(s1));
	}
}