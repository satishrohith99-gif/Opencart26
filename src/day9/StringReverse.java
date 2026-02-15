package day9;

public class StringReverse {

	public static void main(String[] args) {
		
		
		//Method1 - using length() and charAt() methods
		
		String s = "Selenium Java";
		String rev = "";
//		
//		for(int i = s.length()-1; i>=0; i--)
//		{
//			rev = rev + s.charAt(i);
//			
//		}
//		
//		System.out.println(rev);
		
		
		//Method 2 - by converting string to char array
//		
		char ch[] =  s.toCharArray();
		
		for(int i = ch.length-1; i>=0; i--)
		{
			rev = rev+ ch[i];
			
		}
		System.out.println(rev);
			
		
		//Method 3 -using StringBuilder Class
		
		StringBuffer sb = new StringBuffer(s);
		sb.reverse();
		System.out.println(sb);
		
//		//Method 4 - using StringBuilder
//		StringBuilder sd = new StringBuilder("welcome");
//		StringBuilder rev1 = sd.reverse();
//		System.out.println(rev1);
//		
		
		
		
		
		
		

		
		
		
	}

}
