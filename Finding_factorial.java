package vacations_work;
import java.util.Scanner;

public class Finding_factorial {

	public static void main(String[] args) {
		
		int n = 0;
		long result = 1;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter number to find factorial : ");
		n = sc.nextInt();
		sc.close();
		
		if(n>1)
		{
			for(int i=n ; i>0 ; i--)
			{
				result *= i;
			}
			System.out.println("Factorial of number "+n +" is : " +result +".");
		}
		else if(n == 0 || n == 1)
		{
			System.out.println("Factorial of number "+n +" is : 1.");
		}
		else if(n<0)
		{
			System.out.println("Factorial of number negative numbers is not possible.");
		}
	}
}