package day2;

public class DataTypesDemo 
{
	
	public static void main (String[] args)
	{
	
		//Numeric Value data types  - byte, short, int, long 
		
		int a = 100;  //4 bytes
		byte by = 20;  //1 byte
		short sh = 300;  //2 bytes
	    long lo = 1232228288222l; //it should end with literal 'l' if given number has more than 10 digits
		
		System.out.println(a);
		System.out.println(by);
		System.out.println(sh);
		System.out.println("long data type number :" + lo);
		
		//decimal values - to represent decimal values we use - float and double data types
		
		float fl = 12.89f;         //it should end with literal 'f' - size - 2bytes
		double dou =  21.2322222; //4bytes
		
		System.out.println(fl);
		System.out.println(dou);
		
		
		//boolean values - true/false - no default value
		
		boolean bool = true;
		boolean boolf = false;
		boolean check_defaultbool;
		System.out.println(bool);
		System.out.println(boolf);
		
		//char data type - which used to represent single character
		//value should be included in Single quotations.
		//size - 2 bytes
		
		char grade = 'c';
		System.out.println("The Student grade is :" +grade);
		

   //String is an non primitive data type .
   //Which represents  group of characters
   //Start with capital S and it should be included in double quotations.
		
		String name = "Satish yadav";
		System.out.println("My name is : " +name);
		


	
	}

}
