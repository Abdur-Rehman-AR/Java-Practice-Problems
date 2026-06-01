package vacations_work;
import java.util.Scanner;

public class Decimal_to_binary_using_recursion {

	public static void main(String[] args) {
		
		String str = "";
		System.out.print("Enter a Decimal number :- ");
		Scanner sc = new Scanner(System.in);
		
	while(true)
	{
		str = sc.next();
		if(str.matches("[0123456789]+"))
		{
			break;
		}
		else
		{
			System.out.print("Please enter a Decimal number :- ");
		}
	}
	sc.close();
	int n = Integer.parseInt(str);
	String result = Function(n);
	System.out.println("Binary number is :- "+result);
  }
	public static String Function(int n) 
	{
		if(n == 0)
		{
			return "0";
		}
	    else if(n == 1)
		{
			return "1";
		}
		else
		{
			return Function(n/2) +n%2;
		}
		
	}
}