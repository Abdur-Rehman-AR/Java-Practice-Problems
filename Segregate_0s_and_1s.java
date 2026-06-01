package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Segregate_0s_and_1s {

	public static void main(String[] args) {

		// ===>> initializing variables

		int n = 0;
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
				if (n <= 1) 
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

		for (int i = 0; i < n; i++) 
		{
			while (true) 
			{
				try 
				{
					System.out.print("Enter element number " + (i + 1) + " :- ");
					originalList.add(sc.nextInt());
					
					if (originalList.get(i) != 0 && originalList.get(i) != 1) 
					{
						System.out.println("Only 0s and 1s are allowed.");
						originalList.remove(i);
						continue;
					}
					break;
				} 
				catch (Exception e)
				{
					System.out.println("Only integer type values are Allowed :- ");
					sc.nextLine();
				}
			}
		}
		
		//  ===>>  segregating functionality 
		
		for(int j = 0 ; j < n ; j++)
		{
			if(originalList.get(j).equals(0))
			{
				updatedList.add(originalList.get(j));
			}
		}
		for(int k = 0 ; k < n ; k++)
		{
			if(originalList.get(k).equals(1))
			{
				updatedList.add(originalList.get(k));
			}
		}
		System.out.println();
		System.out.println("Original List : " + originalList);
		System.out.println("Updated List : " +updatedList);
		sc.close();
	}
}