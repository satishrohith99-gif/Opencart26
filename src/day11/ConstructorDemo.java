package day11;

public class ConstructorDemo {
	
	int id;
	String x;
	char c;
	
	void display()
	{
		System.out.println(id + x + c);
	}
	
	//Default constructor
	ConstructorDemo()
	{
		id = 20;
		x= "satish";
		c= 'A';
	}
	
	//Parameterized Constructor
	ConstructorDemo(int a, char b, String s1)
	{
		id = a;
		c=b;
		x=s1;
		
		System.out.println("Hello");
	}
	
	
	
	public static void main(String[] args)
	{
		ConstructorDemo cd = new ConstructorDemo();
		cd.display();
		ConstructorDemo cd1 = new ConstructorDemo(100,'a', "sati");
		cd1.display();
	}

	
	
}
