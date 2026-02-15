package day13;

public class ThisKeyWord {
	
	  // class variables/ instance variables
//	 int x;
//	 String s;
//	
//	void setData(int x , String s)
//	{
//		this.x = x;
//		this.s = s;		
//		
//	}
//	
//
//	public static void main(String[] args) {
//		
//		ThisKeyWord tkw = new ThisKeyWord();
//		tkw.setData(10, "Satish");
//		
//		System.out.println(tkw.x + "  "+ tkw.s);
//		
	int x, y;   // class variables/ instance variables

	void setData(int x, int y)    // x and y are the local variables
	{
		this.x=x;
		this.y=y;
	}
	
	
	ThisKeyWord(int x, int y)  //constructor
	{
		this.x=x;
		this.y=y;
		
	}
	void display()
	{
		System.out.println(x+"   "+y);
	}
	
	public static void main(String[] args) 
	{
		//ThisKeyword th=new ThisKeyword();
		
		ThisKeyWord th=new ThisKeyWord(10,20);
		//th.setData(10,20);
		
		th.display();
		

	
	
	}

}
