package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Sorting_array_alphabetically {

	public static void main(String[] args) {
		
		// ===>> initializing variables

		int n = 0;
		String result = null;
		String data;
		ArrayList<String> originalList = new ArrayList<String>();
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
		sc.nextLine();  //  ===>>  we have to consume the newline character because it is giving the error..
		
		// ===>> input for the elements of Array

		System.out.println();
		for (int i = 0; i < n; i++)
		{
			while (true) 
			{
					System.out.print("Enter String number " + (i + 1) + " :- ");
					data = sc.nextLine();
					if(!data.matches("[a-zA-Z ]+"))  //  space at last is for the space which are along with the alphabets
					{
						System.out.println("Only String type values are Allowed.");
					}
					else
					{
						originalList.add(data);
						break;
					}
			}
		}
		System.out.println();
		System.out.println("Original Array : " +originalList);
		
		//  ===>>  functionality for the alphabetic order
		
		for(int j = 0 ; j < n ; j++)
		{				
			for(int k = j+1 ; k < n ; k++)
			{
				if(originalList.get(j).compareTo(originalList.get(k)) > 0)
				{
					result = originalList.get(k);
					originalList.set(k, originalList.get(j));
					originalList.set(j, result);
				}
			}
		}
		System.out.println();
		System.out.println("Alphabetic Order : " +originalList);
	    sc.close();
	}
}