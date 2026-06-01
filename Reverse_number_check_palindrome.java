package vacations_work;
import java.util.Scanner;

public class Reverse_number_check_palindrome {

	public static void main(String[] args) {
		
		String num;
		String result = "";
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Please enter a number :- ");
		num = sc.nextLine();
		sc.close();
		
		for(int i=num.length()-1 ; i>=0 ; i--)
		{
			result += num.charAt(i);
		}
		System.out.println("Reverse numbers is :- " +result);
		
		if(num.equals(result))
		{
			System.out.println("It is a palindrome number.");
		}
		else
		{
			System.out.println("It is not a palindrome number.");
		}

	}
}