package day11;

public class StudentMain {

	public static void main(String[] args) {
		//Assign data using object reference
		
		Student sd = new Student(200,"chakala",'A');
		sd.dispaly();
		sd.sdid = 816285;
		sd.sdname="Satish Yadav";
		sd.grade='A';
		
		sd.dispaly();
		
		//2) assigning data by using user defined method
		sd.display1(813656, "Show", 'A');
		sd.dispaly();
		
		
		//3) using constructor
		

	}

}
