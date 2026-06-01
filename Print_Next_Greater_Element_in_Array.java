package vacations_work;
import java.util.ArrayList;
import java.util.Scanner;

public class Print_Next_Greater_Element_in_Array {

	public static void main(String[] args) {
		
		//  ===>>  initializing variables
		
		int n , i , j , cnt;
		n = i = j = cnt = 0;
		ArrayList<Integer> list = new ArrayList<Integer>();
		Scanner sc = new Scanner(System.in);
		
		//  ===>>  finding the size of Array
		
		while(true)
		{
			try 
			{
				System.out.print("Enter the size of Array :- ");
				n = sc.nextInt();
				if(n <= 0)
				{
					System.out.println("Array Size cannot be less than 1.");
					continue;
				}
				break;
			} 
			catch (Exception e)
			{
				System.out.println("Only integer type values are allowed.");
				sc.nextLine();
			}
		}
		
		//  ===>>  Input for the elements of Array
		
		while(true)
		{
			try 
			{
				for(i = j ; i < n ; i++)
				{
					System.out.print("Enter element no " +(i+1) +" :- ");
					list.add(sc.nextInt());
				}
				break;
			} 
			catch (Exception e)
			{
				j = i;
				System.out.println("Only integer type values are allowed.");
				sc.nextLine();
			}
		}
		sc.close();

		for(int k = 0 ; k < n ; k++)
		{
			boolean A = true;
			cnt = list.get(k)+1;
			for(int l = 0 ; l < n ; l++)
			{
				if(A == true)
				{
					if(list.get(l).equals(cnt))
					{
						System.out.println(list.get(k) +" -----> " +cnt);
						A = false;
					}
				}
			}
				if(A == true)
				{
					System.out.println(list.get(k) +" -----> " +"-1");
				}
			}
		}
	}