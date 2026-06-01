package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Print_All_Non_Repeated_Elements_of_Array {

	public static void main(String[] args) {
		
			//  ===>>  initializing variables
		
			int n , cnt; 
			n = cnt = 0;
			ArrayList<Integer> originalList = new ArrayList<Integer>();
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
			System.out.println();
						
			//  ===>>  input for the elements of Array
				
			for(int i = 0 ; i < n ; i++)
			{
				while(true)
				{
					try 
					{
						System.out.print("Enter element number " +(i+1) +" :- ");
						originalList.add(sc.nextInt());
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
			
			//  ===>>  finding non repeated elements
			
			System.out.println();
			System.out.println("Non Repeated integers are as follow.");
			for(int j = 0 ; j < n ; j++)
			{
				cnt = 0;
				for(int k = 0 ; k < n ; k++)
				{
					if(originalList.get(j).equals(originalList.get(k)))
					{
						cnt++;
					}
				}
				if(cnt == 1)
				{
					System.out.println(originalList.get(j));
				}
			}
	}
}