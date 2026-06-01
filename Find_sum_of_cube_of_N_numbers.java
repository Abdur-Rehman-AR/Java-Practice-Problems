package vacations_work;
import java.util.Scanner;

public class Find_sum_of_cube_of_N_numbers {

	public static void main(String[] args) {
		
		int a = 0;
		int b = 0;
		long sum = 0;
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("How many numbers do you want to print cube ?");
		System.out.print("Enter Starting point :- ");
		a = sc.nextInt();
		System.out.print("Enter Ending point :- ");
		b = sc.nextInt();
		
		sc.close();
		
		for(int i=a ; i<=b ; i++)
		{
			sum += (long)i*i*i;
		}
		System.out.println("Sum of cube of numbers from "+a+" to "+b+" is :- "+sum);

	}
}