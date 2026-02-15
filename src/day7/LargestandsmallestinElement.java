package day7;

import java.util.Scanner;

public class LargestandsmallestinElement {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number:");
		int num = sc.nextInt();
		
		int smallest = 9;
		int largest = 0;
		
		while(num!= 0)
		{
			int digit = num%10;
			
			if(digit< smallest)
			{
				smallest = digit;
			}
			if(digit > largest)
			{
				largest = digit;
			}
			
			num/=10;
		}
		System.out.println("largest number : " + largest);
		System.out.println("Smallest Number" + smallest);

	}

}
