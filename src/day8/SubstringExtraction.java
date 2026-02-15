package day8;

public class SubstringExtraction {

	public static void main(String[] args) {
		
		
		//I want to print Selenium only;
		String s = "Selenium30";
//		String s1 = s.substring(0 ,8);
//		System.out.println(s1);
		
		String s2 = s.replaceAll("[0-9]", " ");
		System.out.println(s2);
		
//		String s3  = s.replace("30", "");
//		System.out.println(s3);

	}

}
