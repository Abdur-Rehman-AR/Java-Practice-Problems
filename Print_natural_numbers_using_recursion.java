package vacations_work;
import java.util.Scanner;

public class Print_natural_numbers_using_recursion {

	public static void main(String[] args) {
		
		int n = 0;
		int cnt = 1;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("How many natural numbers do you want to print ? ");
		while(true)
		{
			try
			{
				n = sc.nextInt();
				break;
			}
			catch(Exception e)
			{
				System.out.println("Please put integer type value :- ");
				sc.next();
			}
		}
		sc.close();
		
		function(n , cnt);
	}

	public static void function(int n , int cnt) 
	{
		if(cnt <= n)
		{
			System.out.print(cnt +" ");
			function(n , cnt+1);
		}
	}
}