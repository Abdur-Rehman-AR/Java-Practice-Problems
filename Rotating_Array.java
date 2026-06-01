package vacations_work;
import java.util.ArrayList;
import java.util.Scanner;

public class Rotating_Array {

	public static void main(String[] args) {
		
		//  ===>>  initializing variables
		
		int n = 0;
		int index = -1;
		int m = Integer.MIN_VALUE;
		ArrayList<Integer> Original_List = new ArrayList<Integer>();
		ArrayList<Integer> Rotated_List = new ArrayList<Integer>();
		Scanner sc = new Scanner(System.in);
		
		//  ===>>  Size of Array
		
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
				System.out.println("Only integer type values are allowed.");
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
					System.out.print("Enter Element No " +(i+1) +" :- ");
					Original_List.add(sc.nextInt());
					break;
				} 
				catch (Exception e) 
				{
					System.out.println("Only integer type values are allowed.");
					sc.nextLine();
				}
			}
		}
		
		//  ===>>  input for the element from where rotation start
		
		System.out.println("Choose number from Array from where you want to rotate elements.");
		
		while(true)
		{
			try
			{
				m = sc.nextInt();
				index = Original_List.indexOf(m);
				
					if(index == -1)
					{
						System.out.println("Please Choose Number from the Array.");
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
		sc.close();
		
		//  ===>>  Rotating functionality
		
		for(int p = index ; p < n ; p++)
		{
			Rotated_List.add(Original_List.get(p));
		}
		for(int q = 0 ; q < index ; q++)
		{
			Rotated_List.add(Original_List.get(q));
		}
		
		System.out.println();
		System.out.println("Before Rotation :- " +Original_List);
		System.out.println();
		System.out.println("After Rotation :- " +Rotated_List);
	}
}