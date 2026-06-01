package vacations_work;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Frequency_of_elements_in_java {

	public static void main(String[] args) {
		
		//  ===>>  initializing variables
		
		int n = 0; 
		int cnt = 0;
		ArrayList<Integer> Original_list = new ArrayList<Integer>();
		ArrayList<Integer> Removed_list = new ArrayList<Integer>();
		Scanner sc = new Scanner(System.in);
			
		// ===>>  Size of Array
				
		while(true)
		{
			try 
			{
				System.out.print("Enter the size of Array :- ");
				n = sc.nextInt();
				if(n < 0)
				{
					System.out.println("Array size cannot be less than 0.");
					continue;
				}
				break;
			} 
			catch (Exception e)
			{
				System.out.println("Please enter integer type value :- ");
				sc.nextLine();
			}
		}
		System.out.println();
					
		//  ===>>  input for the elements of Array
			
		for(int i = 0 ; i < n ; i++)
		{
			while(true)
			{
				try 
				{
					System.out.print("Enter element number " +(i+1) +" :- ");
					Original_list.add(sc.nextInt());
					break;
				}
				catch (Exception e) 
				{
					System.out.println("Only integer type values are Allowed :- ");
					sc.nextLine();
				}
			}
		}
		sc.close();
		
		//  ===>>  removed duplicates elements for checking duplication
		
		Removed_list.addAll(Original_list);
		
		for(int j = 0 ; j < n ; j++)
		{
			for(int k = j+1 ; k < n ; k++)
			{
				if(Removed_list.get(j).equals(Removed_list.get(k)))
				{
					Removed_list.remove(k);
					k--;
					n--;
				}
			}
		}

		//   ===>>  finding frequency of sorted each unique number
		
		Collections.sort(Removed_list);
		System.out.println();
		
		for(int j = 0 ; j < Removed_list.size() ; j++)
		{
			for(int k = 0 ; k < Original_list.size() ; k++)
			{
				if(Removed_list.get(j).equals(Original_list.get(k)))
				{
					cnt++;
				}
			}
			System.out.println("Frequency of " +Removed_list.get(j) +" is :- " +cnt);
			cnt = 0;
		}
	}
}