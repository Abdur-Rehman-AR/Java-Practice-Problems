package vacations_work;
import java.util.Scanner;

public class Binary_to_grey {

	public static void main(String[] args) {
	
		String str = "";
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a binary number :- ");
		while(true)
		{
			str = sc.next();
			if (str.matches("[01]+"))
			{
				break;
			}
			else
			{
				System.out.print("Please enter binary number :- ");
			}
		}
		sc.close();
		
		int num = Integer.parseInt(str , 2);
		int right_shift = num >> 1;
		String result = Integer.toBinaryString(num^right_shift);
		System.out.print("Grey code is :- "+result);
	}
}