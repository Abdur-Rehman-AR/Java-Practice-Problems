package vacations_work;
import java.util.Scanner;

public class Diamond_pattern {

	public static void main(String[] args) {
		
		int n = 0;
		System.out.print("Enter the number of rows :- ");
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try
			{
				n = sc.nextInt();
				break;
			}
			catch (Exception e) 
			{
				System.out.print("Please enter the number of rows in number form :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		for(int i = n-2 ; i >= 0 ; i--)
		{
			for(int j = i ; j > 0 ; j--)
			{
				System.out.print(" ");
			}
			for(int k = n-2 ; k >= i+1 ; k--)
			{
				System.out.print("*");
			}
			for(int l = n-1 ; l >= i+1 ; l--)
			{
				System.out.print("*");
			}
			System.out.println();			
		}
		
		for(int i = 1 ; i <= n-1 ; i++)
		{
			for(int k = n-i-1 ; k < n-1 ; k++)
			{
				System.out.print(" ");
			}
			for(int j = i+1 ; j <= n-1 ; j++)
			{
				System.out.print("*");
			}
			for(int j = i+2 ; j <= n-1 ; j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
	}
}