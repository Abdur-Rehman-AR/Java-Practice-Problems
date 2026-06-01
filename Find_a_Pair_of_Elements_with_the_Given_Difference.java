package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Find_a_Pair_of_Elements_with_the_Given_Difference {

	public static void main(String[] args) {
		
		// ===>> initializing variables

		int n = 0;
		int diff = 0;
		boolean found = false;
		ArrayList<Integer> originalList = new ArrayList<Integer>();
		Scanner sc = new Scanner(System.in);

		// ===>> Size of Array

		while (true) 
		{
			try 
			{
				System.out.print("Enter the size of Array :- ");
				n = sc.nextInt();
				if (n < 1) 
				{
					System.out.println("Array size should be larger than 0.");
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

		// ===>> input for the elements of Array

		System.out.println();
		for (int i = 0; i < n; i++)
		{
			while (true) 
			{
				try 
				{
					System.out.print("Enter element number " + (i + 1) + " :- ");
					originalList.add(sc.nextInt());
					break;
				} 
				catch (Exception e)
				{
					System.out.println("Only integer type values are Allowed :- ");
					sc.nextLine();
				}
			}
		}
		
		//  ===>>  Input for difference
		
		System.out.println();
		while(true)
		{
			try 
			{
				System.out.print("Enter the difference you want to check :- ");
				diff = sc.nextInt();
				break;
			} 
			catch (Exception e)
			{
				System.out.println("Only integer types are allowed.");
				sc.nextLine();
			}
		}
				
			
		System.out.println();
		System.out.println("Elements with difference " +diff  +" are ");
			
		for(int j = 0 ; j < n ; j++)
		{
			for(int k = j+1 ; k < n ; k++)
			{
				//  ===>>  math.abs checks for both originalList.get(j)-originalList.get(k) and inverse of it ...
				
				if(Math.abs(originalList.get(j)-originalList.get(k)) == diff)
				{
					System.out.println(originalList.get(j) +" and " +originalList.get(k));
					found = true;
				}
			}
		}
		
		if(found == false)
		{
			System.out.println("Not Present.");
		}
				sc.close();
	}
}