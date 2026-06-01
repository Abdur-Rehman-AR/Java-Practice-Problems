package vacations_work;
import java.util.Scanner;

public class Largest_number_using_ternary_operator {

	public static void main(String[] args) {
		
		int a , b , c ;
		int result = 0;
		a = b = c = Integer.MIN_VALUE;
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try
			{
				if(a == Integer.MIN_VALUE)
				{
					System.out.print("Enter value of a :- ");
					a = sc.nextInt();
				}
				if(b == Integer.MIN_VALUE)
				{
					System.out.print("Enter value of b :- ");
					b = sc.nextInt();
				}
				if(c == Integer.MIN_VALUE)
				{
					System.out.print("Enter value of c :- ");
					c = sc.nextInt();
				}
				break;
			} 
			catch (Exception e)
			{
				System.out.println("Only integer type values are allowed.");
				sc.nextLine();
			}
		}
		sc.close();
		System.out.println();
		result = ((a > b ?  a :  b) > c ? (a > b ?  a :  b) : c);
		
		System.out.println("Largest number is :- " +result);
	}
}