package day7;

import java.util.Scanner;

public class SearchingAnElementAnArray {
	
	public static void main(String[] args)
	{
		int a[]= {10,20,30,40,50,20};
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number :");
		int num = sc.nextInt();
		boolean status = false;
		
		for(int x : a)
		{
			if(x == num)
			{
				System.out.println("Element  found" +  " " + num);
				
				status = true;
				break;
			}
			
		}
		
		if (status == false)
		{
			
	System.out.println("Element not found");
		}
		
		
	}
			
			

}
