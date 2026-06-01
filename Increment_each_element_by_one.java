package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Increment_each_element_by_one {

	public static void main(String[] args) {
		
		//  ===>>  initializing variables
		
		int n , result; 
		n = result = 0;
		ArrayList<Integer> originalList = new ArrayList<Integer>();
		Scanner sc = new Scanner(System.in);
			
		// ===>>  Size of Array
				
		while(true)
		{
				try 
			{
				System.out.print("Enter the size of Array :- ");
				n = sc.nextInt();
				if(n <= 0)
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
		System.out.println();
					
		//  ===>>  input for the elements of Array
			
		for(int i = 0 ; i < n ; i++)
		{
			while(true)
			{
				try 
				{
					System.out.print("Enter element number " +(i+1) +" :- ");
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
		
		//  ===>>  increment each element by 1
		
		System.out.println();
		System.out.println("After Increment");
		
		for(int j = 0 ; j < n ; j++)
		{
			 result = originalList.get(j);
			 System.out.println(result+1);
		}
		sc.close();
	}
}