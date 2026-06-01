package vacations_work;
import java.util.Scanner;

public class Pre_post_increment_decrement {

	public static void main(String[] args) {
		
		int n = 0;
		System.out.print("Enter a number :- ");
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
				System.out.print("Please enter only integer type value :- ");
				sc.nextLine();
			}
		}
		sc.close();
		
		System.out.println("Pre increment");
		for(int i = 1 ; i <= n ; ++i)
		{
			System.out.println(i);
		}
		System.out.println();
		
		System.out.println("Post increment");
		for(int i = 1 ; i <= n ; i++)
		{
			System.out.println(i);
		}
		System.out.println();
		
		System.out.println("Pre decrement");
		for(int i = n ; i >= 0 ; --i)
		{
			System.out.println(i);
		}
		System.out.println();
		
		System.out.println("Post decrement");
		for(int i = n ; i >= 0 ; i--)
		{
			System.out.println(i);
		}
	}
}