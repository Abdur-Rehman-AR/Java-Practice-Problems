package vacations_work;
import java.util.Scanner;

public class Relational_operators {

	public static void main(String[] args) {
		
		int a = Integer.MIN_VALUE;
		int b = Integer.MIN_VALUE;
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try
			{
				if(a == Integer.MIN_VALUE)
				{
					System.out.print("Enter 1st number (a) as integer :- ");
					a = sc.nextInt();
				}
				if(b == Integer.MIN_VALUE)
				{
					System.out.print("Enter 2nd number (b) as integer :- ");
					b = sc.nextInt();
				}
				break;
			}
			catch (Exception e) 
			{
				System.out.println("Please enter integer type value :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		boolean result_1 = (a == b);
		boolean result_2 = (a != b);
		boolean result_3 = (a > b);
		boolean result_4 = (a < b);
		boolean result_5 = (a >= b);
		boolean result_6 = (a <= b);
		
		System.out.println("(a == b) "+result_1);
		System.out.println("(a != b) "+result_2);
		System.out.println("(a > b) "+result_3);
		System.out.println("(a < b) "+result_4);
		System.out.println("(a >= b) "+result_5);
		System.out.println("(a <= b) "+result_6);
		
	}
}