package vacations_work;
import java.util.Scanner;

public class Find_square_of_N_numbers {

	public static void main(String[] args) {
		
		int a = 0;
		int b = 0;
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("How many numbers do you want to print square ?");
		System.out.print("Enter Starting point :- ");
		a = sc.nextInt();
		System.out.print("Enter Ending point :- ");
		b = sc.nextInt();
		
		sc.close();
		
		System.out.println("SQUARE of numbers are as follow :-");
		
		for(int i=a ; i<=b ; i++)
		{
			System.out.println(i +" :- " +(i*i));
		}

	}
}