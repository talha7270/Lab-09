import java.util.*;
public class Activity8{
	public static int countVowels(String s){
		int count=0;
		char ch;
		for (int i = 0 ; i< s.length(); i++){
			 ch=s.charAt(i);
		switch( ch){
		case 'a':
		case 'e':
		case 'o':
		case 'u':
		case 'i':count++;break;
		}}
		return count;
	
}

	public static void main(String [] args){
		Scanner input = new Scanner(System.in);
		System.out.println("Enter a string: ");
		String s1 = input.nextLine();
		System.out.println("The given string has "+countVowels(s1)+" vowels in it.");
}}
