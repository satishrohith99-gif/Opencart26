package day5;

public class NumberOfDigitsCount {

	public static void main(String[] args) {
//Number of digits count

		int num = 9876678;
		int rem =0,count=0;
		
		while(num>0)
		{
		
			num/=10;
			count++;
		}
		System.out.println(count);

	}

}
