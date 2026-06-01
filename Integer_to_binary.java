package vacations_work;
import java.util.Scanner;

public class Integer_to_binary {

	public static void main(String[] args) {
		
		int n = 0;
		String binary = "";
		String t = "";
		System.out.print("Enter a number :- ");
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try
			{
				n = sc.nextInt();
				break;
			}
			catch(Exception e)
			{
				System.out.print("Please enter a number in integer form :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		while(n > 0)
		{
			binary += Integer.toString(n%2);
			n = n/2;
		}
		for(int i = binary.length()-1 ; i >= 0 ; i--)
		{
			t += Integer.toString(binary.charAt(i)-'0');
		}
		System.out.println("Binary form is :- "+t);
	}
}