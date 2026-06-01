package vacations_work;

import java.util.Scanner;

public class No_are_equal_or_not {

	public static void main(String[] args) {
		
		int a = Integer.MIN_VALUE;
		int b = Integer.MIN_VALUE;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter two numbers which you want to check :-");
		while(true)
		{
		try 
		{
			if(a == Integer.MIN_VALUE)
			{
				System.out.println("Number 1 :-");
				a = sc.nextInt();
			}
			if(b == Integer.MIN_VALUE)
			{
				System.out.println("Number 2 :-");
				b = sc.nextInt();
			}
			break;
		}
		catch (Exception e) 
		{
			System.out.println("Please put integer type value.");
			sc.next();
		}
		}
		sc.close();
		
		if(a == b)
		{
			System.out.println(a +" and " +b +" are equal.");
		}
		else
		{
			System.out.println(a +" and " +b +" are not equal.");
		}
		
	}
}