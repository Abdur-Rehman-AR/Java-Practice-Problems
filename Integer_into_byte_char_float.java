package vacations_work;
import java.util.Scanner;

public class Integer_into_byte_char_float {

	public static void main(String[] args) {
		
		int n = 0;
		System.out.print("Enter an integer number :- ");	
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try 
			{
				n = sc.nextInt();
				break;
			} 
			catch (Exception e) 
			{
				System.out.print("Please enter an integer number :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		byte b = (byte) n;
		System.out.println("Byte value is :- "+b);
		char c = (char) n;
		System.out.println("Character value is :- "+c);
		float f = n;
		System.out.println("Float value is :- "+f);
	}
}