package day9;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplcatesFromString {

	public static void main(String[] args) {
		//need to remove duplicates 
		String s = "satish";
		String rev ="";
		String s3 = "";
		
		Set<Character> s1 = new LinkedHashSet();
		
		for(int i =0; i<s.length(); i++)
		{
			
			s1.add(s.charAt(i));
			
			
		}
		System.out.println(s1);
		
		for(char ch : s1)
		{
			 s3 = s3+ch;
		}
		
		
		System.out.println(s3);

	}

}
