package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Find_sum_and_average_of_an_Array {

	public static void main(String[] args) {
		
		// ===>>  initializing variables
		
		int n , i , j , k , sum ;
		double result = 0.0;
		n = i = j = sum = 0;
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
		sc.close();
		
		//   ===>>  Finding Average of Array
		
		for(k = 0 ; k < n ; k++)
		{
			sum += list.get(k);
		}
		System.out.println();
		System.out.println("Sum is :- " +sum);
		result = (double) sum/n;
		System.out.println("Average is :- " +result);				
	}
}