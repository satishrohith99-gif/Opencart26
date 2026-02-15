package day12;

public class CallByValue {
//	int num;
//	void test1()
//	{
//		num=10;
//		System.out.println(num);
//	}
//	
//	void test2()
//	{
//		System.out.println(num);
//	}
	
	
	public static void main(String[] args) {
        Test test=new Test();
		
		int number=100;
		System.out.println("Before method:"+number);//100
		
		test.m1(number);

		System.out.println("After method:"+number); ///100
		
		//practice
		
//		CallByValue cb = new CallByValue();
//		cb.test1();
//		cb.test2();
//		int x = cb.num;
//		System.out.println(x);



	}

}
