package Collection;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class Sample2_Hashset {
	public static void main(String[] args) {
		
		HashSet HT=new HashSet();
		
		HT.add("Shubham");
		HT.add("Shubham");
		HT.add(null);
		HT.add(null);
		
		System.out.println(HT);
		
		for(Object S1:HT) {
			
			System.out.println(S1);
			
		}
		
		System.out.println("=========iterator===========");
		
		
	  Iterator ITR = HT.iterator();
	  
	  while(ITR.hasNext()) {
		  
		  System.out.println(ITR.next());
		  
	  }
	  
	  
	  
	
		
	
		
	
	
		
		}
	

}
