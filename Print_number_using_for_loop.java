package vacations_work;

import java.util.Scanner;

public class Print_number_using_for_loop {

	public static void main(String[] args) {
		
		int n = 0;
		Scanner sc =  new Scanner(System.in);
		
		System.out.println("How many numbers do you want to print ?");
		n = sc.nextInt();
		
		sc.close();
		
		for(int i=1 ; i<=n ; i++)
		{
			System.out.print(i +" ");
		}
	}
}