package vacations_work;
import java.util.Scanner;

public class Hexadecimal_to_binary {

	public static void main(String[] args) {
		
		String num = "";
		System.out.print("Enter a hexadecimal number :- ");
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			num = sc.next();
			if(num.matches("[0-9A-Fa-f]+"))
			{
				break;
			}
			else
			{
				System.out.print("Enter a hexadecimal number (range from 0 to 15) :- ");
			}
		}
		sc.close();
		
		int dec_num = Integer.parseInt(num , 16);
		String result = Integer.toBinaryString(dec_num);
		System.out.println("Binary number is :- "+result);
	}
}