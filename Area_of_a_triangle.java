package vacations_work;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Area_of_a_triangle {

	public static void main(String[] args) {
		
		boolean A = true;
		boolean B = true;
		double base = 0.0;
		double height = 0.0;
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try 
			{
				if(A == true)
				{
					System.out.print("Enter Base of the triangle :- ");
					base = sc.nextDouble();
					A = false;
				}
				if(B == true)
				{
					System.out.print("Enter Height of the triangle :- ");
					height = sc.nextDouble();
					B = false;
				}
				break;
			}
			catch (InputMismatchException e)
			{
				System.out.println("Please put in integer type.");
				sc.nextLine();
			}
		}
		sc.close();
		
		System.out.println("Area of the Triangle is :- " +(0.5 * base * height));
	}
}