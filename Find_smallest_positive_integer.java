package vacations_work;
import java.util.ArrayList;
import java.util.Scanner;

public class Find_smallest_positive_integer {

	public static void main(String[] args) {
		
		//  ===>>  initializing variables
		
		int n = 0; 
		ArrayList<Integer> list = new ArrayList<Integer>();
		Scanner sc = new Scanner(System.in);
		
		// ===>>  Size of Array
			
		while(true)
		{
			try 
			{
				System.out.print("Enter the size of Array :- ");
				n = sc.nextInt();
				if(n < 0)
				{
					System.out.println("Array size cannot be less than 0.");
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
			
		for(int i = 0 ; i < n ; i++)
		{
			while(true)
			{
				try 
				{
					System.out.print("Enter element number " +(i+1) +" :- ");
					list.add(sc.nextInt());
					break;
				}
				catch (Exception e) 
				{
					System.out.println("Only integer type values are Allowed :- ");
					sc.nextLine();
				}
			}
		}
		sc.close();
		
		//  ===>>  Finding smallest positive integer
		
		for(int j = 1 ; j < Integer.MAX_VALUE ; j++)
		{
			boolean found = true;
			
			for(int k = 0 ; k < n ; k++)
			{
				if(list.get(k) == j)
				{
					found = false;
					break;
				}
			}
			if(found == true)
			{
				System.out.println("Smallest positive integer is :- " +j);
				break;
			}
		}
	}
}