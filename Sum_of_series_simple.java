package vacations_work;
import java.util.Scanner;

public class Sum_of_series_simple {

	public static void main(String[] args) {
		
		int n = 0;
		int cnt = 1;
		double result = 0.0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number till which you want to find sum of series :- ");
		while(true)
		{
			try 
			{
				n = sc.nextInt();
				break;
			} 
			catch (Exception e) 
			{
				System.out.print("Please put integer type value :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		for(int i = 0 ; i < n ; i++)
		{
			result += 1.0/cnt;
			cnt++;
		}
		System.out.println("Sum of 1st " +n +" terms is :- " +result);
	}
}