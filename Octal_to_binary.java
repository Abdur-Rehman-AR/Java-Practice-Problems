package vacations_work;
import java.util.Scanner;

public class Octal_to_binary {

	public static void main(String[] args) {
		
		String str = "";
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter an octal number :- ");
		while(true)
		{
			str = sc.next();
			if(str.matches("[01234567]+"))
			{
				break;
			} 
			else 
			{
				System.out.print("Please enter an octal number :- ");
			}
		}
		sc.close();
		
		int num = Integer.parseInt(str , 8);
		String result = Integer.toBinaryString(num);
		System.out.print("Binary number is :- "+result);
	}
}