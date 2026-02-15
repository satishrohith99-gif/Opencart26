package day6;

public class SingleDimensionArray {

	public static void main(String[] args) {
		
		//1.Initialization
		
		int a[] = new int[5];
		
		//2.Assigning values into array
		a[0] = 100;
		a[1] = 200;
		a[2] = 300;
		a[3] = 400;
		a[4] = 500;
		
		//3. to find size of an array
		System.out.println(a.length);
		
		//4.To read single values from an array
		
		System.out.println(a[1]);
		System.out.println(a[2]);
		
		//5. to read multiple values from an array
		for(int i =0; i<a.length; i++)
		{
			System.out.println(a[i]);
			
		}
		
		//Enhanced for loop
		for(int x : a)
		{
			System.out.println(x);
		}
		

	}

}
