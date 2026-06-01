package vacations_work;

import java.util.Scanner;

public class Reverse_number {

	public static void main(String[] args) {
		
		String n ;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number :- ");
		n = sc.nextLine();
		
		sc.close();

		System.out.print("Reverse numbers are as follow :- ");
		for(int i=n.length()-1 ; i>=0 ; i--)
		{
			System.out.print(n.charAt(i));
		}
	}
}