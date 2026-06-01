package vacations_work;

import java.util.Scanner;

public class Reverse_number_and_find_sum {

	public static void main(String[] args) {
		
		int num = 0;
		String num2 = "";
		String result = "";
		int sum = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number :- ");
		while(true)
		{
			try 
			{
				num = sc.nextInt();
				break;
			} 
			catch (Exception e) 
			{
				System.out.println("Please put integer type value.");
				sc.next();
			}
		}
		sc.close();

		num2 = Integer.toString(num);
		
		for(int i=num2.length()-1 ; i>=0 ; i--)
		{
			result += num2.charAt(i);
		}
		System.out.println("Reverse number is :- "+result);
		
		do
		{
			sum += num%10;
			num = num/10;
		}
		while(num > 0);
		
		System.out.println("Sum of digits is :- " +sum);
	}
}