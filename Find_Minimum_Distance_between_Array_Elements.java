package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Find_Minimum_Distance_between_Array_Elements {

	public static void main(String[] args) {
		
		//  ===>>  initializing variables
		
		int n , i , j , cnt , x , y , cnt_2;
		n = i = j = cnt = x = y = cnt_2 = 0;
		boolean A , B , C;
		A = B = true;
		C = false;
		ArrayList<Integer> list = new ArrayList<Integer>();
		Scanner sc = new Scanner(System.in);
		
		//  ===>>  finding the size of Array
		
		while(true)
		{
			try 
			{
				System.out.print("Enter the size of Array :- ");
				n = sc.nextInt();
				if(n <= 0)
				{
					System.out.println("Array Size cannot be less than 1.");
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
		
		//  ===>>  Input for the elements of Array
		
		while(true)
		{
			try 
			{
				for(i = j ; i < n ; i++)
				{
					System.out.print("Enter element no " +(i+1) +" :- ");
					list.add(sc.nextInt());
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
		

		//  ===>>  input for x from array
		
		while(true)
		{
			try 
			{
				if(A == true)
				{
					System.out.print("Enter value of x :- ");
					x = sc.nextInt();
					while(true)
					{
						for(i = 0 ; i < n ; i++)
						{
							if(list.get(i).equals(x))
							{
								A = false;
								break;
							}
							else
							{
								A = true;
							}
						}
						break;
					}
					if(A == true)
					{
						System.out.println("Please enter element from array list.");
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
			
		//  ===>>  input for y from array
			
		while(true)
		{
			try 
			{
				if(B == true)
				{
					System.out.print("Enter value of y :- ");
					y = sc.nextInt();
				while(true)
					{
						for(j = 0 ; j < n ; j++)
						{
							if(list.get(j).equals(y))
							{
								B = false;
								break;
							}
							else
							{
								B = true;
							}
						}
						break;
					}
					if(B == true)
					{
						System.out.println("Please enter element from array list.");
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
		sc.close();
		
		//  ===>>  Now finding minimum distance from x to y
		
		while(true)
		{
			for(int z = 0 ; z < n ; z++)
			{
				if(list.get(z).equals(x) || list.get(z).equals(y))
				{
					cnt_2++;
					C = true;
				}
				if(cnt_2 == 2)
				{
					break;
				}
				if(C == true)
				{
					cnt++;
				}
			}
			break;
		}
		System.out.println("Minimum distance between " +x +" and " +y +" is :- " +cnt);
	}
}