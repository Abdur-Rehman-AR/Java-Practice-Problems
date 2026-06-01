package vacations_work;
import java.util.Scanner;

public class Floyds_Triangle {

	public static void main(String[] args) {
		
		int n = 0;
		int cnt = 0;
		System.out.print("Enter the numbers of rows :- ");
		Scanner sc = new Scanner(System.in);
		
		while(true)
		{
			try
			{
				n = sc.nextInt();
				break;
			}
			catch(Exception e)
			{
				System.out.print("Please enter in numbers the number of rows :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		for(int i = 1 ; i <= n ; i++)
		{
			for(int j = i ; j > 0 ; j--)
			{
				cnt++;
				System.out.print(cnt +" ");
			}
			System.out.println();
		}
	}
}