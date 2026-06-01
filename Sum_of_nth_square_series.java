package vacations_work;
import java.util.Scanner;

public class Sum_of_nth_square_series {

	public static void main(String[] args) {
		
		int n = 0;
		double result = 0.0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number till you want to know sum of square series :- ");
		while(true)
		{
			try 
			{
				n = sc.nextInt();
				break;
			} 
			catch (Exception e) 
			{
				System.out.print("Please enter number in integer form :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		for(int i = 1 ; i <= n ; i++)
		{
			result += Math.pow(i, 2);
		}
		System.out.println("Sum of nth square series is :- " +result);
	}
}