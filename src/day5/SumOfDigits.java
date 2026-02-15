package day5;

public class SumOfDigits {

	public static void main(String[] args) {
		
		//sum of digits in a number
	  int num = 4567;
	  int rem =0;
	  int sum=0;
	  
	  while(num!=0)
	  {
		  rem = num%10;
		 sum = sum+rem;
		num/=10;
		  
	  }
	  System.out.println(sum);
	  	

	}

}
