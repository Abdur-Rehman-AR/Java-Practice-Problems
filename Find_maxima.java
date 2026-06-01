package vacations_work;
import java.util.Scanner;

public class Find_maxima {

	public static void main(String[] args) {
		
		//  ===>>  initializing variables
		
		int n , i , j;
		i = j = n = 0;
		boolean A = true;
		Scanner sc = new Scanner(System.in);
		
		//  ===>>  input for the size of Array
		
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
		
		int[] a = new int[n];
		
		while(true)
		{
			try 
			{
				for(i = j ; i < n ; i++)
				{
					System.out.print("Enter element number " +(i+1) +" :- ");
					a[i] = sc.nextInt();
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
		
		//  ===>>  Finding Actual Maxima
		
		while(true)
		{
			if(A == true)
			{
				if(a[0] > a[1])
				{
					System.out.println("Maxima is :- " +a[0]);
					A = false;
					break;
				}
			}
			
			if(A == true)
			{
				for(int k = 1 ; k <= a.length-2 ; k++)
				{
					if(a[k] > a[k-1] && a[k] > a[k+1])
					{
						System.out.println("Maxima is :- " +a[k]);
						A = false;
						break;
					}
				}
			}
			
			if(A == true)
			{
				if(a[n-1] > a[n-2])
				{
					System.out.println("Maxima is :- " +a[n-1]);
					break;
				}
			}
		}
	}
}