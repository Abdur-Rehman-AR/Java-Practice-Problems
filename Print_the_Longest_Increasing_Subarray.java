package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Print_the_Longest_Increasing_Subarray {

	public static void main(String[] args) {
		
		// ===>> initializing variables

		int n = 0;
		int a = 0;
		int cnt = 0;
		int start = 0;
		int end = 0;
		ArrayList<Integer> list = new ArrayList<Integer>();
		ArrayList<Integer> list_2 = new ArrayList<Integer>();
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
		System.out.println();
		System.out.println("Original Array :- " +list);
		
		//  ===>>  finding the longest increasing Sub-Array
		
		for(int j = 0 ; j < n ; j++)
		{
			a = 1;   // ===>>  Reset length of current increasing sub-Array
			for(int k = j + 1 ; k < n ; k++)
			{
				if(list.get(k) > list.get(k - 1))
				{
					a++;
				}
				else
				{
					break;
				}
			}
			
			if(cnt < a)
			{
				cnt = a;
				start = j;
				end = j + cnt;
			}
		}
		
		//  ===>>  loop for printing the Answer
		
		for(int z = start ; z < end ; z++)
		{
			list_2.add(list.get(z));
		}
		
		System.out.println("Longest Increasing SubArray :- " +list_2);
		sc.close();
	}
}