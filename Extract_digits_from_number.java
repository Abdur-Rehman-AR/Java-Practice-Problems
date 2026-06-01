package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Extract_digits_from_number {

	public static void main(String[] args) {
		
		int n;
		int rem;
		ArrayList<Integer> arr = new ArrayList<Integer>();
		System.out.print("Enter number whose you want to check digits :- ");
		Scanner sc = new Scanner(System.in);
		
		while(true)
		{
			try
			{
				n = sc.nextInt();
				break;
			}
			catch (Exception e)
			{
				System.out.println("Please put integer type value.");
				sc.next();
			}
		}
		sc.close();

		while(n > 0)
		{
			rem = n%10;
			n = n / 10;
			arr.add(rem);
		}
		System.out.println("Your digits of the number are as follow :- ");
		for(int i = arr.size()-1 ; i >= 0 ; i--)
		{
			System.out.println(arr.get(i));
		}
	}
}