package vacations_work;

import java.util.Scanner;

public class Swap_numbers {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int temp;
		int a = Integer.MIN_VALUE;
		int b = Integer.MIN_VALUE;
		
		while(true)
		{
		try 
		{
			if(a == Integer.MIN_VALUE)
			{
			System.out.println("Enter value of a :- ");
			a = sc.nextInt();
			}
			
			if(b == Integer.MIN_VALUE)
			{
			System.out.println("Enter value of b :- ");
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
				
		System.out.println("BEFORE SWAP :- ");
		System.out.println("a = "+a);
		System.out.println("b = "+b);
		
		temp = a;
		a = b;
		b = temp;
		
		System.out.println("AFTER SWAP :- ");
		System.out.println("a = "+a);
		System.out.println("b = "+b);
	}
}