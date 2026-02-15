package day6;

public class SumofElementsinArray {
	
	public static void main(String[] args)
	{
		int a[] = {1,2,3,4,5};
		int sum = 0;
		int sum1 = 0;
		
		for(int i = 0; i<a.length; i++)
		{
			sum = sum+ a[i];
		
		}
		System.out.println(sum);
		
		//Enhanced for loop
		for(int x : a)
		{
			sum1 =  sum1+ x;
		}
		
		System.out.println(sum1);
		
	}

}
