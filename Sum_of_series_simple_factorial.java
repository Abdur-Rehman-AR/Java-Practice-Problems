package vacations_work;
import java.util.Scanner;

public class Sum_of_series_simple_factorial {

	public static void main(String[] args) {
		
		int n = 0;
		int value = 1;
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
			value = i;
			long fun = function(value);
			result += 1.0/fun;
		}
		System.out.println("Sum of series of is :- " +result);
		
	}
	public static long function(int m)
	{

		long fac_mul =  1;
		while(m > 1)
		{
			fac_mul *= m;
			m--;
		}
		return fac_mul;
	}
}