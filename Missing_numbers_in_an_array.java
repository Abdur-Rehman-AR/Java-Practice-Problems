package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Missing_numbers_in_an_array {

	public static void main(String[] args) {
		
		// ===>>  initializing variables
		
		int n = 0;
		ArrayList<Integer> list = new ArrayList<Integer>();
		Scanner sc = new Scanner(System.in);
		
		// ===>>  Size of Array
		
		while(true)
		{
			try 
			{
				System.out.print("Enter the size of Array :- ");
				n = sc.nextInt();
				if(n <= 1)
				{
					System.out.println("Array size should be larger than 1.");
					continue;
				}
				break;
			} 
			catch (Exception e)
			{
				System.out.println("Only integer type values are allowed.");
				sc.nextLine();
			}
		}
		
		//  ===>>  input for the elements of Array
		
		for(int i = 0 ; i < n ; i++)
		{
			while(true)
			{
				try 
				{
					System.out.print("Enter element number " +(i+1) +" :- ");
					list.add(sc.nextInt());
					break;
				}
				catch (Exception e) 
				{
					System.out.println("Only integer type values are Allowed :- ");
					sc.nextLine();
				}
			}
		}
		
		//  ===>>  finding maximum number
		
		int m = list.get(0);
		
		for(int j = 1 ; j < n ; j++)
		{
			if(m < list.get(j))
			{
				m = list.get(j);
			}
		}
	
		//  ===>>  finding missing numbers
		
		System.out.println();
		System.out.println("Missing Elements :");
		
		for(int l = 1 ; l < m ; l++)
		{
			boolean notFound = true;
			for(int k = 0 ; k < n ; k++)
			{
				if(l == list.get(k))
				{
					notFound = false;
					break;
				}
			}
			if(notFound == true)
			{
				System.out.println(l);
			}
		}
		sc.close();
	}
}