package Collection;

import java.util.Iterator;
import java.util.TreeSet;

public class Sample7_Treeset {
	
	public static void main(String[] args) {
		
		TreeSet TR=new TreeSet();
		
		TR.add(100);
		TR.add(101);
		TR.add(102);
		TR.add(103);
		TR.add(104);
		TR.add(105);
		TR.add(106);
		
		System.out.println(TR);
        System.out.println(TR.size());
        System.out.println(TR.contains(105));
        System.out.println(TR.isEmpty());
        System.out.println(TR.getFirst());
        System.out.println(TR.getLast());
        TR.pollFirst();
        TR.pollLast();
        System.out.println(TR);
        
        for(Object S1:TR) {
        	
        	System.out.println(S1);
        	
        }
        
        System.out.println("=========Print data using iterator===============");
        
        Iterator ITR = TR.iterator();
        
        while(ITR.hasNext()) {
        	
        	System.out.println(ITR.next());
        	
        }
        
        System.out.println("===================PRinty using decending iterator==================");
        
        Iterator ITRR = TR.descendingIterator();
        
        while(ITRR.hasNext()) {
        	
        	System.out.println(ITRR.next());
        	
        }
        
        
        
		
	}

}
