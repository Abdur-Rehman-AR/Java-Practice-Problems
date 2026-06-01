package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Merge_two_Arrays {

	public static void main(String[] args) {
		
		// ===>>  initializing variables
		
			int n_1 , n_2 , i , j , k , l , z , a , temp;
			i = j = k = l = n_1 = n_2 = 0;
			boolean A , B;
			A = B = true;
			ArrayList<Integer> list_1 = new ArrayList<Integer>();
			ArrayList<Integer> list_2 = new ArrayList<Integer>();
			ArrayList<Integer> list = new ArrayList<Integer>();
			Scanner sc = new Scanner(System.in);
			
			// ===>>  Size of both Arrays
			
			while(true)
			{
				try 
					{
						if(A == true)
						{
							System.out.print("Enter the size of 1st Array :- ");
							n_1 = sc.nextInt();
							
							if(n_1 <= 1)
							{
								System.out.println("Array size cannot be 1 or less than 1.");
								continue;
							}
							A = false;
						}
						if(B == true)
						{
							System.out.print("Enter the size of 2nd Array :- ");
							n_2 = sc.nextInt();
							
							if(n_2 <= 1)
							{
								System.out.println("Array size cannot be 1 or less than 1.");
								continue;
							}
							B = false;
						}
					break;
				} 
				catch (Exception e)
				{
					System.out.println("Please enter integer type value :- ");
					sc.nextLine();
				}
			}
			
			//  ===>>  input for the elements of 1st Array
			
			System.out.println();
			System.out.println("ENTER ELEMENTS OF 1st ARRAY");
			while(true)
			{
				try 
				{
					for(i = j ; i < n_1 ; i++)
					{
						System.out.print("Enter element number " +(i+1) +" :- ");
						list_1.add(sc.nextInt());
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
			
		//  ===>>  input for the elements of 2nd Array
			
			System.out.println();
			System.out.println("ENTER ELEMENTS OF 2nd ARRAY");
			
			while(true)
			{
				try 
				{
					for(k = l ; k < n_2 ; k++)
					{
						System.out.print("Enter element number " +(k+1) +" :- ");
						list_2.add(sc.nextInt());
					}
					break;
				} 
				catch (Exception e) 
				{
					j = l;
					System.out.println("Only integer type values are Allowed :- ");
					sc.nextLine();
				}
			}
			
			//  ===>> Putting both Arrays in one Array
			
			for(int x : list_1)
			{
				list.add(x);
			}
			for(int y : list_2)
			{
				list.add(y);
			}
			
			//  ===>>  Bubble Sorting
			
			for(z = 0 ; z < list.size() ; z++)
			{
				for(a = z+1 ; a < list.size() ; a++)
				{
					if(list.get(z) > list.get(a))
					{
						temp = list.get(z);
						list.set(z , list.get(a));
						list.set(a , temp);
					}
				}
			}
			System.out.println("Two merged Arrays are :- " +list);
			
			sc.close();
	}
}