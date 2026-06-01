package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Cyclically_Permute_the_Elements_of_an_Array {

	public static void main(String[] args) {
		
	//  ===>>  initializing variables
		
		int n , i , j;
		n = i = j = 0;
		ArrayList<Integer> list = new ArrayList<Integer>();
		ArrayList<Integer> list_2 = new ArrayList<Integer>();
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
					System.out.println("Array size cannot be 0 or less than 0.");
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
				
		//  ===>>  input for the elements of Array
						
		while(true)
		{
			try 
			{
				for(i = j ; i < n ; i++)
				{
					System.out.print("Enter element number " +(i+1) +" :- ");
					list.add(sc.nextInt());
				}
				break;
			} 
			catch (Exception e) 
			{
				j = i;
				System.out.println("Only integer type values are Allowed :- ");
				sc.nextLine();
			}
		}
		System.out.println();
		System.out.println("Array is :- " +list);
		sc.close();
				
		//  ===>>  putting elements on left shift
		
		for(int k = 1 ; k < n ; k++)
		{
			list_2.add(list.get(k));
		}
		list_2.add(list.get(0));
		
		System.out.println("Cyclically Permute Array is :- " +list_2);
		
	}
}