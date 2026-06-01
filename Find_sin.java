package vacations_work;
import java.util.Scanner;

public class Find_sin {

	public static void main(String[] args) {
		
		double n = 0;
		System.out.print("Enter a number in Degrees :- ");
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try 
			{
				n = sc.nextDouble();
				break;
			} 
			catch (Exception e) 
			{
				System.out.print("Please enter in numbers form :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		double radian = Math.toRadians(n);
		double result = Math.sin(radian);
		System.out.println("Sin value of " +n +" is :- " +result);
		
	}
}