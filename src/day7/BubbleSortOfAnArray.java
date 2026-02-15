package day7;

import java.util.Arrays;

public class BubbleSortOfAnArray {

	public static void main(String[] args) {
		
		
		int a [] = {50,20,40,10,100};
		int temp;
		System.out.println("Before Sorting an array: " + Arrays.toString(a));
		
		for(int i = 0; i<a.length-1; i++) //Number of passes
		{
			for(int j = 0; j<a.length-1; j++) //Iterations in each pass
			{
				if(a[j] > a[j+1])
				{
					 temp = a[j];
					a[j] = a[j+1];
					a[j+1] = temp;
				}
				
			
	}
			
		
		
	}
		
		System.out.println("After Sorting an array:"+ Arrays.toString(a));
}
}
