package day5;

public class EvenOddDigitCount {

	public static void main(String[] args) {
//even and odd number digit count in given number

		int num= 1234567891;
		int rem =0;
		int evencount=0, oddcount =0;
				
         while(num!=0)
         {
        	 rem = num%10;
        	 if(rem%2 ==0)
        	 {
        		evencount++; 
        		 
        	 }
        	 else
        	 {
        		 oddcount++;
        		 
        	 }
        	 num/=10;
        	 
         }
         
         System.out.println(evencount + ": even number count");
         System.out.println(oddcount + ": odd count number");
         
         
        	 
	}

}
