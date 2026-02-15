package day7;

import java.util.Arrays;

public class SortingElementsInArray {

	public static void main(String[] args) {
		
//		int [] a = { 800, 900, 600,300,300,100};
		
//		System.out.println("Before Starting :" + Arrays.toString(a));
//		Arrays.sort(a); //this will sort elememts
//		System.out.println("After sorting :" + Arrays.toString(a));
//		
		
		//Sorting strings
				String a[]= {"A","C","B","E","D"};
				
				System.out.println("Before sorting:"+ Arrays.toString(a));  //[A, C, B, E, D]
				Arrays.sort(a);  // this will sort elements
				System.out.println("After sorting:"+ Arrays.toString(a));  //[A, B, C, D, E]

	}

}
