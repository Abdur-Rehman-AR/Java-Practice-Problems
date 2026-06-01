package vacations_work;
import java.util.Scanner;

public class Decimal_to_binary_octal_hexadecimal {

	public static void main(String[] args) {
		
		String num = "";
		System.out.print("Enter a decimal number :- ");
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			num = sc.nextLine();
			if(num.matches("[0123456789]+"))
			{
				break;
			}
			else
			{
				System.out.print("Please enter a decimal number :- ");
			}
		}
		sc.close();
		
		int d = Integer.parseInt(num);
		
		String binary = Integer.toBinaryString(d);
		String octal = Integer.toOctalString(d);
		String hexadecimal = Integer.toHexString(d);
		System.out.println();
		System.out.println("Binary number is :- "+binary);
		System.out.println("Octal number is :- "+octal);
		System.out.println("HexaDecimal number is :- "+hexadecimal);
	}
}