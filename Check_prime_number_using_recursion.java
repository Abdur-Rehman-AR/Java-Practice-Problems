package vacations_work;

import java.util.Scanner;

public class Check_prime_number_using_recursion {

	public static void main(String[] args) {
		
		int n = 0;
		int i = 2;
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
		
		if(n <= 1)
		{
			System.out.println(n +" is not a prime number.");
		}
		else if(n == 2 || n == 3)
		{
			System.out.println(n +" is a prime number.");
		}
		else
		{
			fun(n , i);
		}
		
	}

	public static void fun(int m, int i) {
		
		if(m > i)
		{
			if(m%i == 0)
			{
				System.out.println(m +" is not a prime number.");
			}
			else
			{
				fun(m , i+1);
			}
		}
		else
		{
			System.out.println(m +" is a prime number.");
		}
		
	}
}