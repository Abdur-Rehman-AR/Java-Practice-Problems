package vacations_work;
import java.util.Scanner;

public class Find_leap_year {

	public static void main(String[] args) {
		
		int year = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the year :- ");
		year = sc.nextInt();
		
		sc.close();
		
		if((year%4 == 0 && year%100 != 0) || year%400 == 0)
		{
			System.out.println(year +" is a leap year.");
		}
		else
		{
			System.out.println(year +" is not a leap year.");
		}
	}
}