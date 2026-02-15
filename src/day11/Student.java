package day11;

public class Student {
	
	//Assign data using object reference
	
	int sdid;
	String sdname;
	char grade;
	
	
	void dispaly()
	{
		System.out.println(sdid + " " + sdname + "  "+ grade);
	}
	
	
	//2) assigning data by using user defined method
	
	void display1(int id, String na, char ch)
	{
		sdid = id;
		sdname = na;
		grade = ch;
	}
	
	//3) using constructor
	
	Student(int id1, String na1, char c)
	{
		sdid = id1;
		sdname = na1;
		grade = c;
		
	}
	
	

}
