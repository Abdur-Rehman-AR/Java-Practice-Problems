package vacations_work;

import java.util.Scanner;

public class Sum_of_digits_recursion {

	public static void main(String[] args) {
		
		int n = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter a number :-");
		while(true)
		{
			try 
			{
				n = sc.nextInt();
				break;
			} 
			catch (Exception e) 
			{
				System.out.println("Please put integer type value :-");
				sc.next();
			}
		}
		sc.close();
		
		int result = quo(n);
		System.out.print("Sum of digits :- " +result);
	}

	public static int quo(int m) 
	{
		if(m == 0)
		{
			return 0;
		}
		else
		{
			return (m%10) + quo(m/10);
		}
	}
}