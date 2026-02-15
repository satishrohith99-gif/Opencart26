package day9;

import java.util.ArrayList;

public class ReverseEachWordInString {

	public static void main(String[] args) {
		
		ArrayList<String> al = new ArrayList();
		
	
		//method 1 using String Buffer Class
		
		String s = "Welcome to java";
		     String words[]   =    s.split("\\s");
		     String reverse = "";
		     
		   for(String w : words )  
		   {
		   StringBuffer sb = new StringBuffer(w);
			 
			   sb.reverse();
			   reverse = reverse + sb + " ";
		   }
       System.out.println(reverse);
       
       
       //Method2 using nested for loops
       
      String s1 = "Welcome to Selenium";
      String words1[] = s1.split(" ");
      String reverseword = "";
    
      
      for(int i = 0; i<=words1.length-1; i++)
      {
    	  String word2 = words1[i];
    	  String reverse1 ="";
    	  
    	  for(int j = word2.length()-1; j>=0; j--)
    	  {
    		 
    		  reverse1 = reverse1 + word2.charAt(j) ;
    	
    	  }
    	  reverseword = reverseword+ reverse1 + " ";
      }
       System.out.println(reverseword);
	}

}
