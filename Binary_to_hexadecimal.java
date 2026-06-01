package vacations_work;
import java.util.Scanner;

public class Binary_to_hexadecimal {

	public static void main(String[] args) {

		String n = "";
		int sum = 0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a binary number :- ");
		
		while(true)
		{
			n = sc.next();
			if(n.matches("[01]+"))
			{
				break;
			}
			else
			{
				System.out.print("Please enter a binary number :- ");
			}
		}
		sc.close();
		for(int i = n.length()-1 ; i >= 0 ; i--)
		{
			sum += Character.getNumericValue(n.charAt(i))*Math.pow(2, n.length()-1-i);
		}
		String hexadecimal = Integer.toHexString(sum);
		System.out.println("The hexadecimal value is :- "+hexadecimal.toUpperCase());
	}
}