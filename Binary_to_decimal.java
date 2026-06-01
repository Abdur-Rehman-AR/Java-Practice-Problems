package vacations_work;
import java.util.Scanner;

public class Binary_to_decimal {

	public static void main(String[] args) {
		
		String n = "";
		double sum = 0;
		int result = 0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Please enter a binary number :- ");
		
		while(true)
		{
			n = sc.next();
				if(n.matches("[01]+"))
				{
					break;
				}
				else
				{
					System.out.print("Please enter number in binary form :- ");
				}
		}
		sc.close();
		
		for(int i = n.length()-1 ; i >= 0 ; i--)
		{
			int digit = n.charAt(i)-'0';
			sum += digit*Math.pow(2 , n.length()-i-1);
		}
		result = (int)sum;
		System.out.println("The deciaml representation of "+n +" is "+result+".");
	}
}