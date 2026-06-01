package vacations_work;

import java.util.Scanner;

public class Vowl_cons_dig {

	public static void main(String[] args) {
		
		char n;
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please enter a Character :- ");
		n = sc.next().charAt(0);
		sc.close();
		
		if(n == 'A' || n == 'E' || n == 'I' || n == 'O' || n == 'U' ||
				n == 'a' || n == 'e' || n == 'i' || n == 'o' || n == 'u')
		{
			System.out.println(n +" is a vowel.");
		}
		else if((n >= 'B' && n <= 'D') || (n >= 'F' && n <= 'H') || (n >= 'J' && n <= 'N') ||
                (n >= 'P' && n <= 'T') || (n >= 'V' && n <= 'Z') || (n >= 'b' && n <= 'd') ||
                (n >= 'f' && n <= 'h') || (n >= 'j' && n <= 'n') || (n >= 'p' && n <= 't') ||
                (n >= 'v' && n <= 'z'))
		{
			System.out.println(n +" is a consonant.");
		}
		else if(n >= '0' && n <= '9')
		{
			System.out.println(n +" is a digit.");
		}
		else
		{
			System.out.println(n +" is a special character.");
		}
							
	}
}