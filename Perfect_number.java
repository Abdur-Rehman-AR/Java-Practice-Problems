package vacations_work;

import java.util.Scanner;

public class Perfect_number {

	public static void main(String[] args) {
		
		int n = 0;
		int sum = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number :- ");
		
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
		for(int i=1 ; i<n ; i++)
		{
			if(n%i == 0)
			{
				sum += i;
			}
		}
		if(sum == n)
		{
			System.out.println(n +" is a perfect number.");
		}
		else
		{
			System.out.println(n +" is not a perfect number.");
		}
	}
}