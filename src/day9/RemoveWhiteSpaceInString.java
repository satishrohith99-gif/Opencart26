package day9;

public class RemoveWhiteSpaceInString {

	public static void main(String[] args) {
		
		
		String s = "  s el    e ni u m";
		String s1 = s.replaceAll(" ", "");
		//String s1 = s.trim();  // this will not remove middle spaces
      System.out.println(s1);
	}

}
