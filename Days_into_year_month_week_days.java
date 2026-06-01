package vacations_work;
import java.util.Scanner;

public class Days_into_year_month_week_days {

	public static void main(String[] args) {
		
		long days = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the days :- ");
		days = sc.nextLong();
		
		sc.close();
		
		int year = (int) (days/365);
		int rem1 = (int) (days%365);
		
		int month = rem1/30;
		int rem2 = rem1%30;
		
		int week = rem2/7;
		
		int day = rem2%7;
		
		System.out.println("Years :- "+year);
		System.out.println("Months :- "+month);
		System.out.println("Weeks :- "+week);
		System.out.println("Days :- "+day);
	}
}