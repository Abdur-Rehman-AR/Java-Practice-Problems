package vacations_work;
import java.util.Scanner;

public class LCM {

	public static void main(String[] args) {
		
		int a = 0;
		int b = 0;
		int x = 0;
		int y = 0;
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
		
		if(a == 0 && b == 0 || a == 0 && b == 1 || a == 1 && b == 0)
		{
			System.out.println("LCM is 0");
		}
		else if(a == 1 && b == 1)
		{
			System.out.println("LCM is 1");
		}
		else
		{
			for(int i = 2 ; i <= Integer.MAX_VALUE ; i++)
			{
				x = a%i;
				if(x == 0)
				{
					x = a/i;
					break;
				}
			}
			for(int i = 2 ; i <= Integer.MAX_VALUE ; i++)
			{
				y = b%i;
				if(y == 0)
				{
					y = b/i;
					break;
				}
			}
			int result = (x*y)*2;
			System.out.println("LCM is :- " +result);
		}
	}
}