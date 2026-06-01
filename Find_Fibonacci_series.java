package vacations_work;
import java.util.ArrayList;

public class Find_Fibonacci_series {

	public static void main(String[] args) {
		
		int n = 100;
		long a = 0;
		long b = 1;
		long c = 0;
		
		ArrayList<Long> list = new ArrayList<Long>(n);
		list.add(a);
		list.add(b);
		
		while(list.size()<n)
		{
			c = a+b;
			list.add(c);
			a = b;
			b = c;
		}	
		System.out.println("Fibonacci series of 100 numbers is :- ");
		for(int i=0 ; i<n ; i++)
		{
			System.out.println(list.get(i));
		}
	}
}