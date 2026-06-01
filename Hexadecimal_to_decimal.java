package vacations_work;
import java.util.Scanner;

public class Hexadecimal_to_decimal {

	public static void main(String[] args) {
		
		String num = "";
		int result = 0;
		System.out.print("Enter a hexadecimal number :- ");
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			num = sc.next();
			if(num.matches("[0-9]+"))
			{
				result = Integer.parseInt(num , 16);
				System.out.println("Decimal number is :- "+result);
				break;
			}
			else if(num.matches("[A-Fa-f]+"))
			{
				result = Integer.parseInt(Integer.toString(Integer.parseInt(num , 16)) , 16);
				System.out.println("Decimal number is :- "+result);
				break;
			}
			else
			{
				System.out.print("Enter a hexadecimal number (range from 0 to 9 or a to f) :- ");
			}
		}
		sc.close();
	}
}