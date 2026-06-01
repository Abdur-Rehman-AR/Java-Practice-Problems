package vacations_work;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
	
		
		Scanner scanner = new Scanner(System.in);
        String input;

        while (true) {
            System.out.print("Enter binary digits: ");
            input = scanner.nextLine();
            if (input.matches("[0]")) {
                System.out.println("Valid binary input: " + input);
                break;
            } else {
                System.out.println("Invalid input. Only 0 and 1 are allowed.");
            }
        }
	}
}