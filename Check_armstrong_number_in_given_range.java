package vacations_work;
import java.util.ArrayList;

public class Check_armstrong_number_in_given_range {

	public static void main(String[] args) {
	
		int a = 1;
		int b = 1000;
		int rem = 0;
		int sum = 0;
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		
		for(int i=a ; i<=b ; i++)
		{
			int j = i;
			while(j>0)
			{
				rem = j%10;
				sum += rem*rem*rem;
				j = j/10;
			}
			if(sum == i)
			{
				list.add(sum);
			}
			sum = 0;
		}
		System.out.println("Armstrong numbers from 1 to 1000 :- ");
		for(int i : list)
		{
			System.out.println(i);
		}
	}
}