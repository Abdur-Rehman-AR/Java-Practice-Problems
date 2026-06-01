package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Count_Occurrence_of_an_Element_in_Array {

	public static void main(String[] args) {
		
		// ===>>  initializing variables
		
		int n , i , j , k , m , cnt;
		n = i = j = m = cnt = 0;
		boolean A = true;
		ArrayList<Integer> list = new ArrayList<Integer>();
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
				
		//  ===>>  input for element , which is to be checked for occurrence
				
		while(true)
		{
			try 
			{
				System.out.print("Enter the number , you want to check occurrence of :- ");
				m = sc.nextInt();
				break;
			} 
			catch (Exception e)
			{
				System.out.println("Only integer type values are allowed.");
				sc.nextLine();
			}
		}
		sc.close();
		System.out.println();
		
		//   ===>>   Applying occurrence method
		
		for(k = 0 ; k < n ; k++)
		{
			if(m == list.get(k))
			{
				cnt++;
				A = false;
			}
		}
		if(A == false) 
		{
			System.out.println("Occurrence of " +m +" in array is :- " +cnt);
		}
		
		if(A == true)
		{
			System.out.println("Number is not present in Array.");
		}
	}
}