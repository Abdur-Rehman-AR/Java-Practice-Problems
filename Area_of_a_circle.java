package vacations_work;
import java.util.Scanner;

public class Area_of_a_circle {

	public static void main(String[] args) {
		
		double radius = 0.0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the radius of the Circle :- ");
		while(true)
		{
			try
			{
					radius = sc.nextDouble();
					break;
			} 
			catch (Exception e)
			{
				System.out.print("Please put in integer type :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		System.out.println("Area of the Circle is :- " +(Math.PI*Math.pow(radius, 2)));
	}
}