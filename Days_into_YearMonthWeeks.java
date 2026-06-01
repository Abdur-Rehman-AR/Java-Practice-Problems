package vacations_work;
import java.util.Scanner;

public class Days_into_YearMonthWeeks {

	public static void main(String[] args) {
		
		int days = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the days :- ");
		days = sc.nextInt();
		
		sc.close();
		
		System.out.println("Years are :- " +(days/365));
		System.out.println("Months are :- " +(days/30));
		System.out.println("Weeks are :- " +(days/7));
		
	}
}