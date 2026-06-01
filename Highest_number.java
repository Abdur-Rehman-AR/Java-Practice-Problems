package vacations_work;

import java.util.Scanner;

public class Highest_number {

	public static void main(String[] args) {
		
		int a = Integer.MIN_VALUE ;
		int b = Integer.MIN_VALUE ;
		int c = Integer.MIN_VALUE ;
		
		int max = 0;
		int max_num = 0;
		
		Scanner sc = new Scanner(System.in);
		
		while(true)
		{
		try 
		{
			if(a == Integer.MIN_VALUE )
			{
				System.out.println("Enter no 1 :- ");
				a = sc.nextInt();	
			}
			
			if(b == Integer.MIN_VALUE )
			{
			System.out.println("Enter no 2 :- ");
			b = sc.nextInt();
			}
		
			if(c == Integer.MIN_VALUE )
			{
			System.out.println("Enter no 3 :- ");
			c = sc.nextInt();
			}
			
			break;
		}
		catch (Exception e) 
		{
			System.out.println("Put integer type value please.");
			sc.next();
		}
		}
		sc.close();
		
		if(b > a)
		{
			max = a;
		}
		else
		{
			max = b;
		}
		
		if(max > c)
		{
			max_num = max;
		}
		else
		{
			max_num = c;
		}
	System.out.println("So the maximum number from " +a +"," +b +"," +c +" is "+max_num);
	}
}