package vacations_work;

import java.util.Scanner;

public class Even_Odd_and_their_sum {

	public static void main(String[] args) {
		
		int n;
		int[] arr;
		int even_sum =0 ;
		int odd_sum =0 ;
		
		System.out.println("How many numbers do you want to check ?");
		Scanner sc = new Scanner(System.in);
		
		while(true)
		{
		try 
		{
			n = sc.nextInt();
			break;
		} 
		catch (Exception e) 
		{
			System.out.println("Please put any integer type value.");
			sc.next();
		}
		}
		
		arr = new int[n];
		
		for(int i = 0 ; i<n ; i++)
		{
			System.out.println("Please enter number "+(i+1));
			try 
			{
				arr[i] = sc.nextInt();
			} 
			catch (Exception e) 
			{
				System.out.println("Please put any integer type value.");
				sc.next();
				i--;
			}
		}
		sc.close();
		
		for(int i : arr)
		{
			if(i%2 == 0)
			{
				System.out.println("The number "+i+" is even.");
				even_sum += i ;
			}
			else
			{
				System.out.println("The number "+i+" is odd.");
				odd_sum += i ;
			}
		}
		
		System.out.println("Sum of even numbers :- "+even_sum);
		System.out.println("Sum of odd numbers :- "+odd_sum);
	}
}