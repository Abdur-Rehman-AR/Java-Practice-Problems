package vacations_work;
import java.util.Scanner;

public class Table_in_triangular_form {

	public static void main(String[] args) {
		
		int n = 0;
		int cnt = 0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number till which you want to check table :- ");
		while(true)
		{
			try 
			{
				n = sc.nextInt();
				break;
			} 
			catch (Exception e)
			{
				System.out.print("Please enter number in integer form :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		for(int i = 1 ; i <= n ; i++)
		{
			cnt++;
			for(int j = 1 ; j <= i ; j++)
			{
				System.out.print(cnt*j +" ");
			}
			System.out.println();
		}
	}
}