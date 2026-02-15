package day19;

public class FinallyBlock {
	
public static void main(String[] args) {
		
		String s=null;
		
		try
		{
		System.out.println(s.length());
		}
		catch(ArithmeticException e)
		{
			System.out.println("exception handled...");
		}
		finally   //finally block will use for closing statements and finally block always execute enclosed statements in finally block
		//even though exception handled or not handled or exception  not Occurred.
		{
			System.out.println("entered into finally block......");
		}
		

	}


}
