package day9;

public class Counteachoccurenceinstring {

	public static void main(String[] args) {
		
		String s ="satish";
		int count;
		char[] ch = s.toCharArray();
		 
		for(int i =0; i<s.length();i++)
		{
			count =1;
			if(ch[i]=='0')
			{
				continue;
			}
			for(int j =i+1; j<s.length(); j++)
			{
				if(ch[i] == ch[j])
				{
					count++;
					 ch[j] = '0';
				}
				
	
			}
			
			System.out.println(ch[i] +" "+ count);
			
			
		}
		

	}

}
