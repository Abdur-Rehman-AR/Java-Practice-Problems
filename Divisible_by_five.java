package vacations_work;

import java.util.Scanner;

public class Divisible_by_five {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n = 0;
		int[] num;
		
		while(true)
		{
		try 
		{
			System.out.println("How many numbers do you want to add ?");
			n = sc.nextInt();
			break;
		} 
		catch (Exception e) 
		{
			System.out.println("put integer type value.");
			sc.next();
		}
		}
			
		num = new int[n];
		
		for(int i=0 ; i<num.length ; i++)
		{
			try 
			{
				System.out.println("Please enter number "+(i+1));
				num[i] = sc.nextInt();
			} 
			catch (Exception e)
			{
				System.out.println("Put integer type value");
				sc.next();
				i--;
			}
		}
		sc.close();
		
		System.out.println("Numbers are :- ");
		
		for(int i=0 ; i<num.length ; i++)
			{
				System.out.println(num[i]);
			}
		
		System.out.println();
		
		for(int i=0 ; i<num.length ; i++)
		{		
		if(num[i] % 5 == 0)
		{
			System.out.println(num[i]+" is divisible by 5.");
		}
		else
		{
			System.out.println(num[i]+" is not divisible by 5.");
		}
		}
	}
}