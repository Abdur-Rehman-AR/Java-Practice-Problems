package vacations_work;
import java.util.ArrayList;
import java.util.Scanner;

public class Removing_duplicates_from_Array {

	public static void main(String[] args) {
		
		// ===>>  initializing variables
		
		int n , i , j;
		i = j = n = 0;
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
		sc.close();
		
		//  ===>>   Showing Actual Array
		
		System.out.println();
		System.out.println("Before Removing Duplicate Elements");
		System.out.println(list);
		
		
		//   ===>>  Showing Array After Removing Duplicate Elements 
		
		System.out.println();
		System.out.println("After Removing Duplicate Elements");
		
		for(int l = 0 ; l < n ; l++)
		{
			for(int m = l+1 ; m < n ; m++)
			{
				if(list.get(l).equals(list.get(m)))
				{
					list.remove(m);
					n--;
					m--;
				}
			}
		}
			System.out.print(list);
	}
}