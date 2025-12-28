package Collection;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

public class Sample4_hashset {
	private static final String S1 = null;
	private static final String S11 = null;

	public static void main(String[] args) {
		
		HashSet HT=new HashSet();
		
		HT.add("Shubham");
		HT.add("Himanshu");
		HT.add("123");
		HT.add(12.3f);
		HT.add('O');
		HT.add(13.6d);
		
		
		System.out.println(HT);
		HT.remove('O');
		
		System.out.println(HT);
		
		System.out.println(HT.isEmpty());
		System.out.println(HT.contains("Himanshu"));
		System.out.println(HT.size());
		
		
		
		System.out.println("==============Print data using  For each loop=================");
		
		
		for(Object S1:HT) {
			
			System.out.println(S1);
			
		}
		
		System.out.println("============== prinytv using  iterator===================");
		
		Iterator ITT = HT.iterator();
		
		while(ITT.hasNext()) {
			
			System.out.println(ITT.next());
			
		}
		
		System.out.println("=============================");
		
		
		
		HT.clear();
		
		System.out.println(HT);
		
	    
		
		
		
		
	}

}
