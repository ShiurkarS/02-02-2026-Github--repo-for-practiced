package Logical_Proggram;

import java.util.HashMap;
import java.util.Set;

public class Hashmap_occurance_of_each_String_in_a_statement {
	
//	public static void main(String[] args) {
//		
//		
//		String str="hi from shubham shiurkar";
//		
//		 String[] ar = str.split(" ");
//		 
//		 HashMap<String, Integer>mp=new HashMap<>();
//		 
//		 for(int i=0; i<=ar.length-1; i++) {
//			 
//			 String S1 = ar[i];
//			 
//			 if(mp.containsKey(S1)) {
//				 
//				 mp.put(S1, mp.get(S1));
//				 
//				 
//			 }
//			 else {
//				 mp.put(S1, 1);
//				 
//			 }
//			 
//		 }
//		 
//		 Set<String> allkeys = mp.keySet();
		 
//		 for(String key:allkeys) {
//			 
//			 System.out.println(key+"-"+mp.get(key));
//			 
//		 }
		 
		 
//		 for(String key:allkeys) {
//			 
//			 if(mp.get(key)>1) {
//				 
//				 System.out.println(key+"-"+mp.get(key));
//				 
//			 }
//			 
//		 }
		 
		 
		
		 
//		 for(String key:allkeys) {
//			 
//			 if(mp.get(key)==1) {
//				 
//				 System.out.println(key+"="+mp.get(key));
//				 
//			 }
//			 
//		 }
		
	
	
	public static void main(String[] args) {
		
		
		String str="my name is shubham";
		String[] ar = str.split(" ");
		HashMap<String, Integer>mp=new HashMap<>();
		
		
		
		for(int i=0; i<=ar.length-1; i++) {
			
			String S1 = ar[i];
			
			if(mp.containsKey(S1)) {
				
				mp.put(S1, mp.get(S1));
				
				
			}
			else {
				
				mp.put(S1, 1);
				
			}
			
		}
		
		Set<String> allkeys = mp.keySet();
		
		for(String key:allkeys) {
			
			System.out.println(key+"-"+mp.get(key));
			
		}
		
		
		
	}
			
		
		
		
		
		
	

				
		
		

	

}
