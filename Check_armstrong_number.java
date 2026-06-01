package vacations_work;

import java.util.Scanner;

public class Check_armstrong_number {

	public static void main(String[] args) {
		
		int n = 0;
		int n2 = 0;
		int sum = 0;
		int rem = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number :- ");
		
		while(true)
		{
			try
			{
				n2 = n = sc.nextInt();
				break;
			}
			catch(Exception e)
			{
				System.out.println("Please put integer type value :- ");
				sc.next();
			}
		}
		sc.close();
		
		while(n > 0)
		{
			rem = n%10;
			sum += rem*rem*rem ;
			n = n/10;
		}
		if(sum == n2)
		{
			System.out.println(n2 +" is a armstrong number.");
		}
		else
		{
			System.out.println(n2 +" is not a armstrong number.");
		}
	}
}