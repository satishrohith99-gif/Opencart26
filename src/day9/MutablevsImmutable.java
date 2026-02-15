package day9;

import java.util.Arrays;

public class MutablevsImmutable {

	public static void main(String[] args) {
		int a[]= {20,30,50,10};
		int b[] = a.clone();
		String [] s = { "satish", "rohith"};
		
		System.out.println(Arrays.toString(a)); //[20, 30, 50, 10]

		Arrays.sort(a);   // array is mutable mutable - can change
		Arrays.sort(s);
		
		System.out.println(Arrays.toString(a)); //[10, 20, 30, 50]

		System.out.println(Arrays.toString(b)); //[10, 20, 30, 50]
		System.out.println(Arrays.toString(s));
         
	}

}
