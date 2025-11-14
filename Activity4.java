import java.util.Scanner;
public class Activity4{

	public static int numOfDaysInAYear(int year ){
		int days=0;
		if (year%4==0 && year %100 != 0 || year % 400 ==0)
			days=366;
			
		else 
			days = 365;
		return days;
}

	public static void main(String [] args){
		int year = 2000;
		for (int i = year; year <=2020; year++){
			System.out.println("The number of days in "+year+" is "+numOfDaysInAYear(year));
		}

}}