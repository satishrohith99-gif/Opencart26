package day9;

import java.util.Arrays;

public class CountWordsInString {

	public static void main(String[] args) {
		
		//Method1
		
		String s = "selenium java automation ";
		
	String[] s1=	s.split(" ");
    int count = s1.length;
	System.out.println(Arrays.toString(s1));
	System.out.println(count);
	
	
	//method2
	String s2 = "automation  framework";
	int count2 =1;
	for(int i =0; i<=s2.length()-1; i++)
	{
		if((s2.charAt(i) == ' '  && s2.charAt(i+1) != ' '))
		{
			count2++;
		}
			
		
	}
	
	System.out.println(count2);
	}

}
