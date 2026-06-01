package vacations_work;
import java.util.Scanner;

public class Binary_to_octal {

	public static void main(String[] args) {

		String num = "";
		int sum = 0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a binary number :- ");
		while(true)
		{
			num = sc.next();
			if(num.matches("[01]+"))
			{
				break;
			}
			else
			{
				System.out.print("Please enter binary number :- ");
			}
		}
		sc.close();
		for(int i = num.length()-1 ; i >= 0 ; i--)
		{
			sum += Character.getNumericValue(num.charAt(i))*Math.pow(2, num.length()-1-i);
		}
		String octal = Integer.toOctalString(sum);
		System.out.println("Octal number is :- "+octal);
	}
}