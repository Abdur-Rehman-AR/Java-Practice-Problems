package vacations_work;

import java.util.Scanner;

public class Binary_equivalence_of_a_number {

	public static void main(String[] args) {
		
		int num = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number :- ");
		
		while(true)
		{
			try
			{
				num = sc.nextInt();
				break;
			} 
			catch (Exception e) 
			{
				System.out.print("Please put integer type value :- ");
				sc.next();
			}
		}
		sc.close();
		
		String result = function(num);
		System.out.print("Binary equivalence of the entered number is :- "+result);
	}

	public static String function(int m) 
	{
		if(m == 0)
		{
			return "" ;
		}
		else
		{
			return (m%2) +function(m/2);
		}
	}
}