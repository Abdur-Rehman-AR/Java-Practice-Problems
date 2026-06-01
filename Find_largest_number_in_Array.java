package vacations_work;
import java.util.Scanner;

public class Find_largest_number_in_Array {

	public static void main(String[] args) {
		
		int n , i , j;
		n = i = j = 0;
		int max = Integer.MIN_VALUE;
		int b = Integer.MIN_VALUE;
		int[] array = new int[n];
		Scanner sc = new Scanner(System.in);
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
					System.out.println("Only integers are allow :- ");
					sc.nextLine();
				}
			}
			sc.close();
			
			for(int k = 0 ; k < array.length ; k++)
			{
				max = Integer.max(array[k] , b);
				b = max;
			}
			System.out.println("Largest number in array is :- " +max);
	}
}