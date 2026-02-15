package day20;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {
		
		//Declaration
		String s = "Satish";
		
		ArrayList  myList = new ArrayList();
		//List myList = new ArrayList();
		//ArrayList<String>  myList = new ArrayList<String>();

		
		//Adding data into arraylist
		myList.add(100);
		myList.add("Satish");
		myList.add('A');
		myList.add(true);
		myList.add(10.5);
		myList.add(100);
		myList.add(null);
		myList.add(null);
		
		
		//Size of arraylist
	    System.out.println(myList.size());
	    
	  //Printing arraylist
	    System.out.println("print ArrayList :"+  myList); //[100, Satish, A, true, 10.5, 100, null, null]
	    
	  //Remove element from arraylist
	    myList.remove(5); //here 5 is index of element
	    System.out.println("After removing ArrayList :"+  myList); //[100, Satish, A, true, 10.5, null, null]
	
	    
	  //Insert element in the arraylist
	    myList.add(4 , 200);  //to insert we use add method however we need to provide index number and value in brackets.
	    System.out.println("After inserting ArrayList :"+  myList);  //[100, Satish, A, true, 200, 10.5, null, null]
	    
	    
	  //Modify element in the arraylist (modify/replace/change)
	    myList.set(0 ,500);
	    System.out.println("After modifying ArrayList :"+  myList); //[500, Satish, A, true, 200, 10.5, null, null]
	    
	  //Access specific element from arraylist
	    System.out.println(myList.get(0));
	    
	  //Reading all the elements from arraylist
	    //Using normal for loop
	   /* for(int i =0; i<myList.size(); i++)
	    {
	    	System.out.println(myList.get(i));
	    	
	    }
	    */
	    
	    //using for... each loop/Enhanced loop
	    
	    /*for(Object x : myList)
	    {
	    	System.out.println(x);
	    }
	    */
	    
	    
	  //using iterator
	    Iterator it = myList.iterator();
	    while(it.hasNext())  //Checks whether there is a next element available in the collection.
	    {
	    	Object  x= it.next(); //Returns the next element and moves the cursor forward.
	    	System.out.println(x);
	    	
	    }
	    
	  //Cheking arraylist is empty or not
	    System.out.println("Is arraylist empty?"+ myList.isEmpty()); //false
	    
	    //remove specific elements from array list
	    
	    ArrayList mylist2=new ArrayList();
		mylist2.add(100);
		mylist2.add("Satish");
		
		myList.removeAll(mylist2);
		System.out.println(myList); //[500, A, true, 200, 10.5, null, null]

		//remove all the elemnts/clear
		myList.clear();
		 System.out.println("Is arraylist empty?"+ myList.isEmpty()); //true
		
	}

}
