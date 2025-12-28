package Collection;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

public class Sample3_Linkedlist {
	
	private static final ListIterator S11 = null;
	private static final String S22 = null;

	public static void main(String[] args) {
		
		LinkedList LIT=new LinkedList();
		
		LIT.add("Shubham");
		LIT.add("Himanshu");
		LIT.add('O');
		LIT.add(123.4f);
		LIT.add("dadu");
		LIT.add('P');
		
		System.out.println(LIT);
	   System.out.println(LIT.size());
	   System.out.println(LIT.contains('O'));
	   System.out.println(LIT.isEmpty());
	   System.out.println(LIT.get(2));
	   
	   System.out.println("==========================");
	   
	     LIT.add(1, "Daduuuuuu");	
	     
	     System.out.println(LIT);
	     
	     System.out.println("===========SET============");
	     
	     LIT.set(1, "SHUUUUUU");
	     System.out.println(LIT);
	     
	     System.out.println("===========Print using for loop=============");
	     
	     for(int i=0; i<=LIT.size()-1; i++) {
	    	 
	    	 System.out.println(LIT.get(i));
	    	 
	     }
	     
	     System.out.println("=================Print using for each loop===================");
	     
	     for(Object S11:LIT) {
	    	 
	    	 System.out.println(S11);
	    	 
	     }
	     
	     System.out.println("=================Print using listiterator=======================");
	     
	     ListIterator S1 = LIT.listIterator();
	     
	     
	      while(S1.hasNext()) {
	    	  
	    	  System.out.println(S1.next());
	    	  
	      }
	      
	      System.out.println("====================Print using Iteratortor=========================");
	      
	           Iterator D11 = LIT.iterator();
	           
	           
	           while(D11.hasNext()) {
	        	   
	        	   System.out.println(D11.next());
	        	   
	           }
	      
	      
	   
	      
	      
	      System.out.println("====================Reverse===========================");
	      
	      Collections.reverse(LIT);
	      
	      for(int i=0; i<=LIT.size()-1; i++) {
	    	  
	    	  System.out.println(LIT.get(i));
	    	  
	      }
	     
	   
	}

}
