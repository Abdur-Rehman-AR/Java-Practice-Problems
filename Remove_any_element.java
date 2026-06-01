package vacations_work;
import java.util.ArrayList;
import java.util.Scanner;

public class Remove_any_element {

	public static void main(String[] args) {
		
	//  ===>>  initializing variables
		
		int n , i , j , num;
		n = i = j = num = 0;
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
					System.out.println("Array size cannot be 0 or less than 0.");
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
		
		System.out.println("Array is :- " +list);
		
		//  ===>>  removing elements from list
		
		while(true)
		{
			try 
			{
				System.out.print("Enter any element you want to remove :- ");
				num = sc.nextInt();
				for(int k = 0 ; k < n ; k++)
				{
					if(list.get(k).equals(num))
					{
						list.remove(k);
						A = false;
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
		
		if(A == false)
		{
			System.out.println(list);
		}
		if(A == true)
		{
			System.out.println("Number not found in list.");
		}
	}
}