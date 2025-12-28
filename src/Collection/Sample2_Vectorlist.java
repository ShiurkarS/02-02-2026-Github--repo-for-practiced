package Collection;

import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Sample2_Vectorlist {
	
	public static void main(String[] args) {
		
//		Vector V=new Vector();
//		
//		V.add("Shubham");
//		V.add("Himanshu");
//		V.add("Shubham");
//		V.add(123);
//		V.add(12.4f);
//		V.add('O');
//		V.add(123456);
//		
//		System.out.println(V);
//		System.out.println(V.size());
//		System.out.println(V.contains("Shubham"));
//		System.out.println(V.isEmpty());
//		
//		System.out.println("==========================");
//		
//		V.add(0, "DADU");
//		
//		System.out.println(V);
//		
//		System.out.println("==========================");
//		
//		V.set(0, "Daduuuuuuuuuuuuu");
//		
//		
//		
//		
//		for(int i=0; i<=V.size()-1; i++) {
//			
//			System.out.println(V.get(i));
//			
//		}
//		
//		System.out.println("===============Using for each loop==================");
//		
//		for(Object S1:V) {
//			
//			System.out.println(S1);
//			
//		}
//		
//		System.out.println("==================Using iterator===============================");
//		
//	      Iterator IT = V.iterator();
//	      
//	     while(IT.hasNext()){
//	    	 
//	    	 System.out.println(IT.next());
//	    	 
//	     }
//	     
//	     System.out.println("================Using ListIterator=====================");
//	     
//	     
//	    ListIterator LIT = V.listIterator();
//	    
//	    while(LIT.hasNext()) {
//	    	
//	    	System.out.println(LIT.next());
//	    	
//	    }
//	    
//	    System.out.println("==================Using Enuminator==============================");
//	    
//	    Enumeration ENU = V.elements();
//	    
//	    while(ENU.hasMoreElements()) {
//	    	
//	    	System.out.println(ENU.nextElement());
//	    	
//	    }
//	    
//	    System.out.println("============Reverse===============");
//	    
//	    Collections.reverse(V);
//	    
//	    for(Object S11:V) {
//	    	
//	    	System.out.println(S11);
//	    	
//	    }
//	    
//	    System.out.println("=======================================");
//	    
//	    V.clear();
//	       
//	    
//	    System.out.println(V.size());
		
		Vector v=new Vector();
		
		
		v.add("Shubham");
		v.add("Shubham1");
		v.add("Shubham3");
		v.add("Shubham4");
		
		System.out.println(v.firstElement());
		System.out.println(v.lastElement());
		System.out.println(v.size());
		
	System.out.println("Using for loop");
	
	
	for(int i=0; i<=v.size()-1; i++) {
		
		System.out.println(v.get(i));
		
	}
	
	System.out.println("using for each loop");
	
	for(Object s:v) {
		
		System.out.println(s);
		
	}
	
	System.out.println("========usingiterator=================");
	
	Iterator it = v.iterator();
	
	
	while(it.hasNext()) {
		
		System.out.println(it.next());
		
	}
	
	System.out.println("======using listiterator=========");
	
	
	ListIterator li = v.listIterator();
	
	while(li.hasNext()) {
		
		System.out.println(li.next());
		
	}
	
	System.out.println("========using ilumenator============");
	
	Enumeration ilu = v.elements();
	
	while(ilu.hasMoreElements()) {
		
		System.out.println(ilu.nextElement());
		
	}
	
	System.out.println("=======reverse collectiom==========");
	
	Collections.reverse(v);
	
	
	for(Object SS:v) {
		
		System.out.println(SS);
		
	}
	
	
	

				
		
		
		
		
			}

}
