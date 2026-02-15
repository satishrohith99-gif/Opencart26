package day5;

public class ReverseOfNumberAsm 
{
	public static void main(String[] args)
	{
		
		//Reverse of Number 
		
//		int num = 1234;
//		int rem= 0, rev =0;
//		while (num!=0)
//		{
//			rem = num%10;
//			rev = rev *10+rem;
//			num/=10;
//			
//		}
//		System.out.println(rev);

		
		int num1 = 7899;
		int rev1 =0, rem1;
		
		for(int i = num1; num1!=0; num1/=10)
		{
			rem1 = num1%10;
			rev1 = rev1*10 +rem1;
			
		}
		
	System.out.println(rev1);


		
		
	}

}
