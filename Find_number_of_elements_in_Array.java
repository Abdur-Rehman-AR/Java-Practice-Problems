package vacations_work;

public class Find_number_of_elements_in_Array {

	public static void main(String[] args) {
		
		int[] array = {1,2,3,4,5};
		int cnt = 0;
		
		for(int i = 0 ; i < array.length ; i++)
		{
			cnt++;
		}
		System.out.println("Length of array is :- " +cnt);
		
	}
}