package vacations_work;

import java.util.Scanner;

public class Prime_no_in_given_range {

	public static void main(String[] args) {
		
		int a = Integer.MIN_VALUE;
		int b = Integer.MIN_VALUE;
		int cnt = 0;
		Scanner sc = new Scanner(System.in);
		
		while(true)
		{
			try
			{
				if(a == Integer.MIN_VALUE)
				{
					System.out.print("Enter the lower limit :- ");
					a = sc.nextInt();
				}
				if(b == Integer.MIN_VALUE)
				{
					System.out.print("Enter the higher limit :- ");
					b = sc.nextInt();
				}
				break;
			}
			catch (Exception e) 
			{
				System.out.println("Please enter integer type value.");
				sc.next();
			}
		}
		sc.close();
		
		for(int i = a ; i <= b ; i++)
		{
			for(int j=1 ; j<=i ; j++)
			{
				if(i%j == 0)
				{
					cnt++ ;
				}
			}
				if(cnt == 2)
				{
					System.out.println(i +" is a prime number.");
				}
				cnt = 0;
		}
	}
}