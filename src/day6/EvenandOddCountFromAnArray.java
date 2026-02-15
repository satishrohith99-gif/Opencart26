package day6;

public class EvenandOddCountFromAnArray {

	public static void main(String[] args) {
		
		// Print Even and Odd numbers  from array.
		
		int a[] = {1,2,3,4,5,6};
		int even = 0;
		int odd = 0;
		int even1=0;
		int odd1 = 0;
		
		for(int x : a)
		{
			if(x%2==0)
			{
				even++;
			}
			else
			{
				odd++;
			}
			
		}
		System.out.println("even count : " + even);
		System.out.println("odd count : " + odd);
		
		//Classic for loop
		for(int i = 0; i<a.length; i++)
		{
			if(a[i]%2 ==0)
			{
				even1++;
				
			}
			else
			{
				odd1++;
				
			}
			
		}
		System.out.println("even count : " + even1);
		System.out.println("odd count : " + odd1);

	}

}
