package Casting;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;

import net.bytebuddy.implementation.bytecode.StackManipulation.Size;

public class case1{
	
	private static final int Size = 0;

	public static void main(String[] args) {
		
   
		ArrayList<Object> al=new ArrayList<>();
		al.add("Shubham");
		al.add("bhaurav");
		al.add("Shiurkar");
		al.add("");
		al.add('S');
		al.add(123);
		
		
		System.out.println(al.size());
		System.out.println(al.get(2));
		
		System.out.println("===================");
		
		for(int i=0; i<=al.size()-1; i++) {
			
			System.out.println(al.get(i));
			
		}
		
		
		System.out.println("=======using for each loop=========");
		
		
		for(Object S11:al) {
			
			System.out.println(S11);
			
		}
		
		System.out.println("==============Using iterator==============");
		
		Iterator<Object> it = al.iterator();
		
		
		while(it.hasNext()) {
			
			System.out.println(it.next());
			
		}
		
		
		System.out.println("===========Usinhg listiterator==============");
		
		ListIterator<Object> ltr = al.listIterator();
		
		
		while(ltr.hasNext()) {
			
			System.out.println(ltr.next());
			
		}
		
		System.out.println("reverse the collection ");
		
		
		Collections.reverse(al);
		
		
		System.out.println(al);
		
		
		System.out.println("=======after reverse ========");
		
		for(int i=0; i<=al.size()-1; i++) {
			
			System.out.println(al.get(i));
			
		}
		
		
		System.out.println("=========using for each loop ===============");
		
		for(Object S212:al) {
			
			
			System.out.println(S212);
			
		}
		
		
		
		
		
	
		
		
		
		
		
		
		
		
		
		
	
		

		 
		
	
		 
		
		
		
		
		
		
		
		
		
		
	}
	
}
