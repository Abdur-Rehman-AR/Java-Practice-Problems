package vacations_work;

import java.util.Scanner;

public class Sum_of_digits_in_a_number {

	public static void main(String[] args) {
		
		int a;
		int sum = 0;
		int r = 0;
				
		System.out.print("Please enter number whose you want to find sum of digits :- ");
		Scanner sc = new Scanner(System.in);
		
		while(true)
		{
			try
			{
				a = sc.nextInt();
				break;
			}
			catch (Exception e)
			{
				System.out.println("Please put integer type value.");
				sc.next();
			}
		}
		sc.close();

		while(a>0)
		{
			r = a%10;
			sum = sum+r;
			a = a/10;
		}
		System.out.println("Sum of Digits :- "+sum);
	}
}