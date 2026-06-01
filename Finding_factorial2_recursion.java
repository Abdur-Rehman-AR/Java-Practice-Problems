package vacations_work;
import java.util.Scanner;

public class Finding_factorial2_recursion {

	public static void main(String[] args) {
		
		int n = 0;
		long result = 1;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter number to find factorial : ");
		n = sc.nextInt();
		sc.close();
		if(n>1)
		{
			result = function(n);
			System.out.println("Factorial of number is : "+result);
		}
		else if(n == 0 || n == 1)
		{
			System.out.println("Factorial of number is : "+result);
		}
		else
		{
			System.out.println("Factorial of negative number is not possible.");
		}
	}
	public static long function(int n) 
	{
		if(n>0)
		{
			return n*function(n-1);
		}
		return 1;	
	}
}
