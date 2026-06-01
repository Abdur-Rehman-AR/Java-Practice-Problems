package vacations_work;

import java.util.ArrayList;
import java.util.Scanner;

public class Find_Pythagorean_Triplets_in_Array {

    public static void main(String[] args) {
    	
        // Initialize variables
    	
        int n;
        boolean found = false;
        ArrayList<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        // Input for size of the array
        
        while(true) 
        {
            try 
            {
                System.out.print("Enter the size of Array: ");
                n = sc.nextInt();
                if (n <= 1) 
                {
                    System.out.println("Array size should be larger than 1.");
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

        // Input for the elements of the array
        
        for (int z = 0; z < n; z++) 
        {
            while(true)
            {
                try 
                {
                    System.out.print("Enter element number " + (z + 1) + ": ");
                    list.add(sc.nextInt());
                    break;
                } 
                catch (Exception e) 
                {
                    System.out.println("Only integer type values are allowed.");
                    sc.nextLine();
                }
            }
        }

        // Finding Pythagorean triplets in array
        
        for (int i = 0; i < n; i++) 
        {
            int c = list.get(i);
            int c2 = c * c;
            
            for (int j = 0; j < n; j++)
            {
                if (j == i) 
                {
                	continue; 
                }
                  for (int k = j + 1; k < n; k++) 
                {  
                    if (k == i)
                    	{
                    		continue;  
                    	}
                    int a = list.get(j);
                    int b = list.get(k);
                    if (a * a + b * b == c2)
                    {
                        System.out.println("Pythagorean triplet found: " + a + "^2 + " + b + "^2 = " + c + "^2");
                        found = true;
                    }
                }
            }
        }

        if (!found) 
        {
            System.out.println("No Pythagorean triplets found.");
        }
        sc.close();
    }
}
