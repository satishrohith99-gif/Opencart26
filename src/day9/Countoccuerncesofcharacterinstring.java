package day9;

public class Countoccuerncesofcharacterinstring {

	public static void main(String[] args) {
		
		//Method1 by using replace method
		
		String s = "welcome to java";
		int beforecount = s.length();
		int aftercount = s.replace("a", "").length();
		
		int count = beforecount - aftercount;
		System.out.println(count);
		
		
		//method2
		
		String s1 = "satish yadav";
		int count1 =0;
	
		for(int i =0; i<=s1.length()-1; i++)
		{
			if(s1.charAt(i) == 'a')
			{
				
				count1++;
			}
				
			
		}
		System.out.println(count1);
		
		
		
		

	}

}
