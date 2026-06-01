package vacations_work;
import java.util.Scanner;

public class Reverse_number_using_recursion {

	public static void main(String[] args) {
		
		int num = 0;
		String result = "";
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number :- ");
		num = sc.nextInt();
		sc.close();
		
		result = function(num);
		System.out.println("Reverse number :- "+result);
		
	}

	public static String function(int n) 
	{
		if(n > 0)
		{
			int m = n%10;
			String a = Integer.toString(m);
			return a +function(n/10);
		}
		else
		{
			return "";
		}
	}
}