package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Leaders_in_Array {

	public static void main(String[] args) {

		// ===>> initializing variables

		int n = 0;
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
		
		//  ===>>  leader finding functionality
		
		System.out.println();
		System.out.println("Leaders Elements are :");
		
		for(int j = 0 ; j < n ; j++)
		{
			boolean larger = true;
			for(int k = j+1 ; k < n ; k++)
			{
				if(originalList.get(j) < originalList.get(k))
				{
					larger = false;
					break;
				}
			}
			if(larger == true)
			{
				System.out.println(originalList.get(j));
			}
		}
		sc.close();
	}
}