package day7;

public class LargestandLowestNumberinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a [] = {12, 100, 7, 80, 90, 300, 2, 200};
		int smallest =9;
		int largest = 0;
		
		for(int i =0; i<=a.length-1; i++)
		{
			if(a[i]> largest)
			{
				largest = a[i];
			}
			if(a[i]< smallest)
			{
				smallest = a[i];
			}
			
		}
		
		System.out.println("largest number : " +largest);
		System.out.println("smallest number : " + smallest);
		
		

	}

}
