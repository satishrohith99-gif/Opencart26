package day5;

public class PalindromeNum 
{
	public static void main(String[] args)
	{
		int num = 14641;
		int rev =0, rem;
		int org_num = num;
		while(num!=0)
		{
			rem = num%10;
			rev = rev*10+rem;
			num/=10;				
			
		}
		
		if(org_num  == rev)
		{
			System.out.println(org_num + ": is palindrome number ");
		}
		else
		{
		System.out.println(org_num  + ":is not palindrome number");
		}
	}

}
