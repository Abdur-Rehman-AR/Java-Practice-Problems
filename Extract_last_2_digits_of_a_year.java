package vacations_work;
import java.util.ArrayList;
import java.util.Scanner;

public class Extract_last_2_digits_of_a_year {

	public static void main(String[] args) {
		
		int year = 0;
		int cnt = 1;
		int digit = 0;
		ArrayList<String> list = new ArrayList<String>();
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the year :- ");
		year = sc.nextInt();
		
		sc.close();
		
		while(cnt <= 2)
		{
			digit = year%10;
			list.add(Integer.toString(digit));
			year = year/10;
			cnt++;
		}
		System.out.print("Last 2 digits are :- ");
		for(int i=list.size()-1 ; i>=0 ; i--)
		{
			System.out.print(list.get(i));
		}
	}
}