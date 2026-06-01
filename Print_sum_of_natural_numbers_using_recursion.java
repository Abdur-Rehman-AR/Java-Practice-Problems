package vacations_work;

import java.util.Scanner;

public class Print_sum_of_natural_numbers_using_recursion {

	public static void main(String[] args) {
		
		int n = 0;
		int cnt = 1;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("How many natural numbers do you want to Sum ? ");
		while(true)
		{
			try
			{
				n = sc.nextInt();
				break;
			}
			catch(Exception e)
			{
				System.out.println("Please put integer type value :- ");
				sc.next();
			}
		}
		sc.close();
		
		int result = Function(n , cnt);
		System.out.print("Sum of natural numbers is :- "+result);
	}
	public static int Function(int n , int cnt)
	{
		if(cnt <= n)
		{
			return cnt + Function(n , cnt+1);
		}
		return 0;
	}
}