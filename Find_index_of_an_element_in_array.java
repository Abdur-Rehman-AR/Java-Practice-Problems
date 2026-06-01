package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Find_index_of_an_element_in_array {

	public static void main(String[] args) {
		
		// ===>>  initializing variables
		
		int n , i , j , k , m;
		n = i = j = m = 0;
		boolean A = false;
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
		
		//  ===>>  input for element , which is to be checked for index number
		
		while(true)
		{
			try 
			{
				System.out.print("Enter the number , you want to check positio of :- ");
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
		
		//  ===>>  finding index number of the input element
		
		for(k = 0 ; k < n ; k++)
		{
			if(m == list.get(k))
			{
				System.out.println("Number found at position :- " +(k+1));
				A = true;
			}
		}
		if(A == false)
		{
			System.out.println("Number is not found at any position.");
		}
	}
}