package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Sort_array_in_ascending_order {

	public static void main(String[] args) {
		
		// ===>> initializing variables

		int n = 0;
		int k;
		int value = -1;
		int max;
		ArrayList<Integer> originalList = new ArrayList<Integer>();
		ArrayList<Integer> updatedList = new ArrayList<Integer>();
		Scanner sc = new Scanner(System.in);

		// ===>> Size of Array

		while (true) 
		{
			try 
			{
				System.out.print("Enter the size of Array :- ");
				n = sc.nextInt();
				if (n < 2) 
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
		System.out.println();
		System.out.println("Original Array : " +originalList);
		
		//  ===>>  Ascending Order functionality
		
		int m = n;
		for(int j = 0 ; j < m ; j++)
		{
			max = Integer.MAX_VALUE;
			int s = originalList.size();
			
			for(k = 0 ; k < s ; k++)
			{
				if(originalList.get(k) < max)
				{
					max = originalList.get(k);
					value = k;
				}
			}
			updatedList.add(max);
			originalList.remove(value);
			n--;
		}
		System.out.println("Ascending Order : " +updatedList);
		
		sc.close();
	}
}