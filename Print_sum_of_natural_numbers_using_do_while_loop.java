package vacations_work;

import java.util.Scanner;

public class Print_sum_of_natural_numbers_using_do_while_loop {

	public static void main(String[] args) {
		
		int n = 0;
		int cnt = 1;
		int sum = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("How many natural numbers do you want to Sum ? ");
		while(true)
		{
			try
			{
				n = sc.nextInt();
				break;
			}
			catch(Exception e)
			{
				System.out.println("Please put integer type value :- ");
				sc.next();
			}
		}
		sc.close();
		
		do
		{
			sum += cnt;
			cnt++;
		}
		while(cnt <= n);
		
		System.out.println("Sum :- "+sum);
		
	}
}