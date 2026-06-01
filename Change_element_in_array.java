package vacations_work;
import java.util.ArrayList;
import java.util.Scanner;

public class Change_element_in_array {

	public static void main(String[] args) {
		
			//  ===>>  initializing variables
		
			int n , i , j , a , b;
			n = a = i = j = b = 0;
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
			System.out.println();
			System.out.println("Array Elements are as follow :- ");
			System.out.println(list);
			
			System.out.println();
			while(true)
			{
				try 
				{
					System.out.print("Enter the position you want to change element :- ");
					a = sc.nextInt();
					if(a < 1 || a > n)
					{
						System.out.println("Please pick a position from array.");
						continue;
					}
					a = a-1;
					System.out.print("Enter the Element you want to insert :- ");
					b = sc.nextInt();
					break;
				}
				catch (Exception e) 
				{
					System.out.println("Only integer type values are Allowed.");
					sc.nextLine();
				}
			}		
			sc.close();
			
			list.set(a , b);
			System.out.println();
			System.out.println("Array Elements after modification are as follow :- ");
			System.out.println(list);
	}
}