package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Replace_left_with_greatest_righter_most {

	public static void main(String[] args) {
		
	//  ===>>  initializing variables
		
			int n , i , j;
			n = i = j = 0;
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
						System.out.println("Array size cannot be 1 or less than 1.");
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
			
		//  ===>>  Replacing left element with greatest right most element.
		
		while(true)
		{
			for(int k = 0 ; k < n ; k++)
			{
				for(int l = k+1 ; l < n ; l++)
				{
					for(int m = l+1 ; m < n ; m++)
					{
						if(list.get(l) < list.get(m))
						{
							list.set(l, list.get(m));
						}
					}
					if(list.get(l) > list.get(k))
					{
						list.set(k, list.get(l));
					}
				}
			}
			break;
		}
		list.set(n-1, 0);
		System.out.println();
		System.out.println("After replacing :- " +list);
	}
}