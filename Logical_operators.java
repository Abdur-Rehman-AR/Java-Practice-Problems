package vacations_work;
import java.util.Scanner;

public class Logical_operators {

	public static void main(String[] args) {
		
		
		boolean x = false;
		boolean y = false;
		
		String a = "";
		String b = "";
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter 1 for true and 0 for false for the value of x :- ");
		while(true)
		{
			a = sc.next();
			if(a.matches("[01]")) 
			{
				if(a.equals("0"))
				{
					x = false;
				}
				if(a.equals("1"))
				{
					x = true;
				}
				break;
			} 
			else 
			{
				System.out.print("Please enter only '0' or '1' :- ");
			}
		}
		
		System.out.print("Enter 1 for true and 0 for false for the value of y :- ");
		while(true)
		{
			b = sc.next();
			if(b.matches("[01]")) 
			{
				if(b.equals("0"))
				{
					y = false;
				}
				if(b.equals("1"))
				{
					y = true;
				}
				break;
			} 
			else 
			{
				System.out.print("Please enter only '0' or '1' :- ");
			}
		}
		sc.close();
		System.out.println();
		
		boolean result_1 = x&y;
		System.out.println("x&y :- " +result_1);
		boolean result_2 = x|y;
		System.out.println("x|y :- " +result_2);
		boolean result_3 = !x;
		System.out.println("!x :- " +result_3);
		boolean result_4 = !y;
		System.out.println("!y :- " +result_4);
		boolean result_5 = x^y;
		System.out.println("x^y :- " +result_5);
		boolean result_6 = !x&y | x&!y;
		System.out.println("!x&y | x&!y :- " +result_6);
	}
}