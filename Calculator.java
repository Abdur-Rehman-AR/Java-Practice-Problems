package vacations_work;
import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		
		double a = 0;
		double b = 0;
		char opt;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter 1st value :- ");
		while(true)
		{
			try 
			{
				a = sc.nextDouble();
				break;
			} 
			catch (Exception e)
			{
				System.out.print("Please enter integer type value :- ");
				sc.nextLine();
			}
		}
	
		System.out.print("Enter 2nd value :- ");
		while(true)
		{
			try 
			{
				b = sc.nextDouble();
				break;
			} 
			catch (Exception e)
			{
				System.out.print("Please enter integer type value :- ");
				sc.nextLine();
			}
		}
		
		System.out.print("Please enter Operator :- ");	
		while(true)
		{
			try 
			{
				opt = sc.next().charAt(0);
				break;
			} 
			catch (Exception e)
			{
				System.out.print("Please enter Operator :- ");
				sc.nextLine();
			}
		}
		sc.close();	
		
		if(opt == '+')
		{
			System.out.println("Sum of "+a +" and " +b +" is " +(a+b));
		}
		else if(opt == '-')
		{
			System.out.println("Minus of "+a +" and " +b +" is " +(a-b));
		}
		else if(opt == '*')
		{
			System.out.println("Multiply of "+a +" and " +b +" is " +(a*b));
		}
		else if(opt == '/')
		{
			System.out.println("Division of "+a +" and " +b +" is " +(a/b));
		}
		else if(opt == '%')
		{
			System.out.println("Remainder of "+a +" and " +b +" is " +(a%b));
		}
		else
		{
			System.out.println("You have not enter correct operator.");
		}
	}
}