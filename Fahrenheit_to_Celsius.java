package vacations_work;
import java.util.Scanner;

public class Fahrenheit_to_Celsius {

	public static void main(String[] args) {
		
		int num = 0;
		System.out.print("Enter temperature measurement in fahrenheit :- ");
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try 
			{
				num = sc.nextInt();
				break;
			} 
			catch (Exception e) 
			{
				System.out.print("Please enter temperature measurement in fahrenheit in numbers :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		double result = (5.0/9.0)*(num-32);
		System.out.println("Temperature in celsius is :- "+result);
		
	}
}