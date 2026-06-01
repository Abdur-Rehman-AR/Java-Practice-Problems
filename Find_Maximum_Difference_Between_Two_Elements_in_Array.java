package vacations_work;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Find_Maximum_Difference_Between_Two_Elements_in_Array {

	public static void main(String[] args) {
		
		//  ===>>  initializing variables
		
		int n , i , j ,cnt;
		n = i = j = cnt = 0;
		boolean A = true;
		ArrayList<Integer> a = new ArrayList<Integer>();
		ArrayList<Integer> b = new ArrayList<Integer>();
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
					a.add(sc.nextInt());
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
		sc.close();
		
		//  ===>>  Finding two numbers with maximum difference between them
		
		for(i = 0 ; i < n ; i++)
		{
			for(j = i+1 ; j < n ; j++)
			{
				b.add(Math.abs(a.get(i) - a.get(j)));
			}
		}
		Collections.sort(b);
		
		for(i = 0 ; i < n ; i++)
		{
			for(j = i+1 ; j < n ; j++)
			{
				cnt = (Math.abs(a.get(i) - a.get(j)));
				
					if(cnt == (b.get(b.size()-1)))
					{
						System.out.println("Maximum Difference is between "+a.get(i)+" and "+a.get(j)+" :- "+cnt);
						A = false;
					}
				}
		}
		if(A == true)
		{
			System.out.println("Difference not found.");
		}
	}	
}