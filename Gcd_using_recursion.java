package vacations_work;
import java.util.Scanner;

public class Gcd_using_recursion {

	public static void main(String[] args) {
		
		int a = 0;
		int b = 0;
		boolean A , B;
		A = B = true;
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try 
			{
				if(A == true)
				{
					System.out.print("Enter first number :- ");
					a = sc.nextInt();
					A = false;
				}
				if(B == true)
				{
					System.out.print("Enter second number :- ");
					b = sc.nextInt();
					B = false;
				}
				break;
			} 
			catch (Exception e) 
			{
				System.out.println("Please put integer type value :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		int x = Math.max(a , b);
		int y = Math.min(a , b);
		
		function(x , y);
		
	}

	public static void function(int x, int y)
	{
		if(y > 0)
		{
			int rem = x%y;
			function(y , rem);
		}
		else
		{
			System.out.println("GCD is :- " +x);
		}
	}
}