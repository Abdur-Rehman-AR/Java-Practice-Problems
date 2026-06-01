package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class To_increment_no_by_1 {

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
		int[] sum = new int[arr.size()];
		System.out.print("Your number after increment is :- ");
		for(int i = arr.size()-1 ; i >= 0 ; i--)
		{
			sum[i] = arr.get(i) + 1;
		}
		for(int i = sum.length -1 ; i >= 0 ; i--)
		{
			System.out.print(sum[i]);
		}
	}
}