package vacations_work;
import java.util.Scanner;

public class Long_into_byte {

	public static void main(String[] args) {
		
		long num = 0;
		byte n = 0;
		System.out.print("Enter a number :- ");
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try 
			{
				num = sc.nextLong();
				break;
			} 
			catch (Exception e)
			{
				System.out.print("Please enter number in integer form :- ");
				sc.nextLine();
			}
		}
		sc.close();
		n = (byte) num;
		System.out.print("Byte value is :- "+n);
	}
}