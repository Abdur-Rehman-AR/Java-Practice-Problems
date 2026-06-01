package vacations_work;
import java.util.Scanner;

public class Power_of_a_number {

	public static void main(String[] args) {
		
		int n , p;
		n = p = Integer.MIN_VALUE;
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try 
			{
				if(n == Integer.MIN_VALUE)
				{
					System.out.print("Enter any number whose you want to check power :- ");
					n = sc.nextInt();
				}
				if(p == Integer.MIN_VALUE)
				{
					System.out.print("Enter power of number :- ");
					p = sc.nextInt();
				}
				break;
			} 
			catch (Exception e) 
			{
				System.out.println("Please enter only integer type value :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		System.out.println();
		
		double result = Math.pow(n, p);
		System.out.println("The power " +p +" of number " +n +" is :- " +result);
		
	}
}