package day5;

public class jumpingStatements {
	public static void main(String[] args)
	{
		//break Statement - if we want to exit the  loop after reaching certain point we use break statement.
		
//		for(int i =1; i<=10; i++)
//		{
//			if(i ==5)
//			{
//				break;
//			}
//		
//			System.out.println(i);
//		}
		
		//continue- if we want to skip specific numbers then we use continue statement.
		//i want to skip  2, 4 and 6
		for(int i =1; i<=10; i++)
		{
			if(i==2 || i==4 || i ==6 )
			{
				continue;
				
			}
			System.out.println(i);
			
		}
		
		
		
	}
			

}
