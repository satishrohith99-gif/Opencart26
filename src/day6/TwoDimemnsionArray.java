package day6;

public class TwoDimemnsionArray {

	public static void main(String[] args) {
		
		//2d Array initialization
//		int a[][] = new int[3][2];
		
		//Assigning values into array
		
//		a[0][0] = 100;
//		a[0][1] = 200;
//		a[1][0] = 300;
//		a[1][1] = 400;
//		a[2][0] = 500;
//		a[2][1] = 600;
		int a[][] = { {100,200} , {300,400}, {500,600}};
		
		//to find length/size of an array
		System.out.print(a.length + " ");
		System.out.println(a[0].length);
		
		//to read single value from an array
		
		System.out.println(a[2][0]);
		
		//to read multiple values from an array
		
		for(int i = 0; i<a.length ; i++)
		{
			for(int j = 0; j< a[i].length; j++ )
			{
				System.out.print(a[i][j] + "  ");
			}
			System.out.println();
		}
		
		//Enhanced for loop
		for(int arr[] : a)
		{
			for(int x : arr)
			{
				System.out.print(x +"   ");
			}
			
			System.out.println();
		}
		
		

	}

}
