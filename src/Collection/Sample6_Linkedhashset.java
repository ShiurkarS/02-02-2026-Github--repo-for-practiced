package Collection;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class Sample6_Linkedhashset {
	public static void main(String[] args) {
		
		LinkedHashSet LHS=new LinkedHashSet();
		LHS.add("Shubham");
		LHS.add("Shubham");
		LHS.add(null);
		LHS.add(null);
		LHS.add('O');
		LHS.add(12.3f);
		LHS.add("Himanshu");
		
		System.out.println(LHS);
		System.out.println(LHS.size());
		System.out.println(LHS.isEmpty());
		System.out.println(LHS.contains("Shubham"));
		
		
		for(Object S1:LHS) {
			
			System.out.println(S1);
			
		}
		
		System.out.println("===========iterator============");
		
		Iterator ITR = LHS.iterator();
		
		while(ITR.hasNext())
		{
			System.out.println(ITR.next());
		}
		
		System.out.println("============================");
		
		LHS.remove('O');
		
		System.out.println(LHS);
		
	}
	
	

}
