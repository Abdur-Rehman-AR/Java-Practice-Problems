package vacations_work;
import java.util.Scanner;

public class Adding_2_complex_numbers {

	public static void main(String[] args) {
		
		int a , b , c , d;
		a = b = c = d = Integer.MIN_VALUE;
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try 
			{
				if(a == Integer.MIN_VALUE)
				{
					System.out.print("Enter the real part of 1st number :- ");
					a = sc.nextInt();
				}
				if(b == Integer.MIN_VALUE)
				{
					System.out.print("Enter the imagenary part of 1st number :- ");
					b = sc.nextInt();
				}
				if(c == Integer.MIN_VALUE)
				{
					System.out.print("Enter the real part of 2nd number :- ");
					c = sc.nextInt();
				}
				if(d == Integer.MIN_VALUE)
				{
					System.out.print("Enter the imagenary part of 2nd number :- ");
					d = sc.nextInt();
				}
				break;
			} 
			catch (Exception e) 
			{
				System.out.println("Please put only integer type values.");
				sc.nextLine();
			}
		}
		sc.close();
		System.out.println();
		System.out.println("1st complex number is :- " +a +" + " +b +"i");
		System.out.println("2nd complex number is :- " +c +" + " +d +"i");
		System.out.println();
		System.out.println("Sum of two complex numbers is :- " +(a+c) +" + " +(b+d) +"i");

	}
}