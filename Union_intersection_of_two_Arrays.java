package vacations_work;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Union_intersection_of_two_Arrays {

	public static void main(String[] args) {
		
		//  ===>>  initializing Variables
		
		int n_1 , n_2 , i , j;
		n_1 = n_2 = i = j = 0;
		ArrayList<Integer> list = new ArrayList<Integer>();
		ArrayList<Integer> list_1 = new ArrayList<Integer>();
		ArrayList<Integer> list_2 = new ArrayList<Integer>();
		Scanner sc = new Scanner(System.in);
		
		//  ===>>  Sizes of both Arrays
		
		while(true)
		{
			try 
			{
				if(n_1 == 0)
				{
					System.out.print("Enter the size of 1st Array :- ");
					n_1 = sc.nextInt();
					if(n_1 <= 0)
					{
						System.out.println("Array size cannot be zero or less than zero.");
						continue;
					}
				}
				if(n_2 == 0)
				{
					System.out.print("Enter the size of 2nd Array :- ");
					n_2 = sc.nextInt();
					if(n_2 <=0)
					{
						System.out.println("Array size cannot be zero or less than zero.");
						continue;
					}
				}
				break;
			} 
			catch (Exception e) 
			{
				System.out.println("Only integer type values are allowed.");
				sc.nextLine();
			}
		}
		
		//  ===>>  Elements input for 1st Array
		
		System.out.println();
		System.out.println("**********INPUT FOR THE ELEMENTS OF 1ST ARRAY**********");
		while(true)
		{
			try 
			{
				for(i = j ; i < n_1 ; i++)
				{
					System.out.print("Enter the " +(i+1) +" Element :- ");
					list_1.add(sc.nextInt());
				} 
					break; 
			}
			catch (Exception e) 
			{
				j = i;
				System.out.println("Only integer type values are allowed.");
				sc.nextLine();
			}
		}
		
	//  ===>>  Elements input for 2nd Array
		
			System.out.println();
			System.out.println("**********INPUT FOR THE ELEMENTS OF 2ND ARRAY**********");
			
			i = j = 0;
			
			while(true)
			{
				try 
				{
					for(i = j ; i < n_2 ; i++)
					{
						System.out.print("Enter the " +(i+1) +" Element :- ");
						list_2.add(sc.nextInt());
					} 
						break;
				}
				catch (Exception e) 
				{
					j = i;
					System.out.println("Only integer type values are allowed.");
					sc.nextLine();
				}
			}
			
			//  ===>>  core functionality of finding intersection
			
			for(int k = 0 ; k < n_1 ; k++)
			{
				for(int l = 0 ; l < n_2 ; l++)
				{
					if(list_1.get(k).equals(list_2.get(l)))
					{
						list.add(list_1.get(k));
					}
				}
			}
			
			//   ===>>  removing same elements from array for intersection
			
			for(int x = 0 ; x < list.size() ; x++)
			{
				for(int y = x+1 ; y < list.size() ; y++)
				{
					if(list.get(x).equals(list.get(y)))
					{
						list.remove(y);
					}
				}
			}
			
			System.out.println();
			System.out.println("Intersection is :- " +list);
			
			//  ===>>  Cleared the list array and add other two arrays in list array
			
			list.clear();
			
			for(int p = 0 ; p < n_1 ; p++)
			{
				list.add(list_1.get(p));
			}
			for(int q = 0 ; q < n_2 ; q++)
			{
				list.add(list_2.get(q));
			}
			
			int z = n_1+n_2;
			
			//   ===>>  removing same elements from the union list
			
			for(int r = 0 ; r < n_1+n_2 ; r++)
			{
				for(int s = r+1 ; s < z ; s++)
				{
					if(list.get(r).equals(list.get(s)))
					{
						list.remove(s);
						z--;
					}
				}
			}
			
			//   ===>>  collection method by default arranges the list in ascending order
			
			Collections.sort(list);
			System.out.println("Union is :- " +list);
			
			sc.close();
	}
}