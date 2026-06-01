package vacations_work;
import java.util.Scanner;

public class Sum_of_series_square {

	public static void main(String[] args) {
		
		int n = 0;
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
		for(int i = 1 ; i <= n ; i++)
		{
			result += 1.0/Math.pow(i , 2);
		}
		System.out.println("Sum of series is :- " +result);
	}
}