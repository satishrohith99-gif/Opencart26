package day7;

public class MissingNumberInArray {

	
//	 numbers should be in range
//	 should not have duplicates
//	 no need of sorting order
	public static void main(String[] args) {
		
		int a[] = {1, 2, 4, 5};
		int sum = 0;
		int sum1 = 0;
		
		for(int x : a)
		{
			sum = sum+x;
		
		}
		System.out.println(sum);
		
		for(int i =1 ; i<=5; i++)
		{
			sum1 = sum1+i;
			
			
		}
		System.out.println(sum1);
			
	System.out.println("Missing Number :" + (sum1-sum));

	}

}
