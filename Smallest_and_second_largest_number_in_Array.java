package vacations_work;
import java.util.Scanner;

public class Smallest_and_second_largest_number_in_Array {

	public static void main(String[] args) {
		
		// ===>> Initializing the variables
		
		int n , i , j , temp;
		n = i = j = temp = 0;
		Scanner sc = new Scanner(System.in);
		
		// finding the size of array
		
		System.out.print("How many numbers do you want to add in array ? ");
		while(true)
		{
			try 
			{
				n = sc.nextInt();
				break;
			} 
			catch (Exception e)
			{
				System.out.print("Please enter integer type value :- ");
				sc.nextLine();
			}
		}
			int[] array = new int[n];
			
			// ===>> input for number of Elements for Array
			
			while(true)
			{
				try 
				{
					for(i = j ; i < n ; i++)
					{
						System.out.print("Enter element no " +(i+1) +" :- ");
						array[i] = sc.nextInt();
					}
					break;
				}
				catch (Exception e) 
				{
					j = i;
					System.out.println("Only integers are allowed :- ");
					sc.nextLine();
				}
			}
			sc.close();
			
			// ===>> finding 2nd largest number
			
			for(int m = 0 ; m < n ; m++)
			{
				for(int p = m+1 ; p < n ; p++)
				{
					if(array[m] > array[p])
					{
						temp = array[m];
						array[m] = array[p];
						array[p] = temp;
					}
				}
			}
			
			System.out.println("Second largest number is :- " +array[n-2]);
			
			// ===>> finding smallest number
			
			System.out.println("Smallest number is :- " +array[0]);
			
	}
}