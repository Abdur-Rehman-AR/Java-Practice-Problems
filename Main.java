package vacations_work;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		int[] n = new int[10];
		int k = 0;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Values : ");
		for(int i = 0 ; i < 10 ; i++)
		{
			n[i] = sc.nextInt();
		}
		
		while(k < 10)
		{
			System.out.print(n[k] +",");
			k = k+1;
		}
		sc.close();
	}
}
