package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Find_even_number_at_even_index {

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
		
		//  ===>>  Even At Even Index
		
		for(int j = 0 ; j < n ; j++)
		{
			if(j%2 == 0 && originalList.get(j)%2 == 0)
			{
				System.out.println(originalList.get(j) +" At Index " +j +" is Even.");
			}
		}
		sc.close();
	}
}