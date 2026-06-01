package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Check_plus_minus {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int n;
		int m;
		int[] num;
		ArrayList<Integer> pos = new ArrayList<Integer>();
		ArrayList<Integer> neg = new ArrayList<Integer>();
			
		System.out.println("How many numbers do you want to check ?");
		
		while(true)
		{
			try 
			{
				n = sc.nextInt();
				break;
			} 
			catch (Exception e) 
			{
				System.out.println("Put integer type value");
				sc.next();
			}		
		}
		
		num = new int[n];
		
		for(int i = 0 ; i<n ; i++)
		{
			System.out.println("Please enter number "+(i+1));
			while(true)
			{
				try 
					{
						m = sc.nextInt();
						num[i] = m;
						break;
					} 
				catch (Exception e) 
					{
						System.out.println("Put integer type value.");
						sc.next();
					}
			}
		}
		sc.close();
		
		for(int i=0 ; i<num.length ; i++)
		{
			if(num[i] < 0)
			{
				neg.add(num[i]);
			}
			else if(num[i] > 0)
			{
				pos.add(num[i]);
			}
			else
			{
				System.out.println(num[i]+" is niether negative and positive.");
			}
		}
		System.out.println("Positive numbers are as follow :- "+pos);
		System.out.println("Negative numbers are as follow :- "+neg);
	}
}