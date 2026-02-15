package day20;

import java.util.HashMap;
import java.util.HashSet;

public class AssignmentCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap hm = new HashMap();
		hm.put(101, "Satish");
		hm.put(102, "Yadav");
		hm.put(103, "Kummari");
		
		
		
		for(Object k : hm.keySet())
		{
			System.out.println(k + "   "  + hm.get(k));
			
		}
		
		
		
		

	}

}
