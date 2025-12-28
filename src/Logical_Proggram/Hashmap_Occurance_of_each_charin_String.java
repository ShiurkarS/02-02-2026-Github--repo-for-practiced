package Logical_Proggram;

import java.util.HashMap;
import java.util.Set;

public class Hashmap_Occurance_of_each_charin_String{
	
//	public static void main(String[] args) {
		
//		String str="shubham";
//		
//		HashMap<Character, Integer>mp=new HashMap<>();
//		
//		for(int i=0; i<=str.length()-1; i++) {
//			
//			char S1 = str.charAt(i);
//			
//			if(mp.containsKey(S1)) {
//				
//				mp.put(S1, mp.get(S1)+1);
//				
//				
//			}
//			else {
//				
//				mp.put(S1, 1);
//				
//			}
//			
//			
//		}
//		
//		Set<Character> allkeys = mp.keySet();
		
//		for(Character key:allkeys) {
//			
//			System.out.println(key+"-"+mp.get(key));
//			
//		}
		
		
//		for(Character key:allkeys) {
//			
//			if(mp.get(key)>1) {
//				
//				System.out.println(key+"-"+mp.get(key));
//				
//			}
//			
//		}
		
		
//		for(Character key:allkeys) {
//			
//			if(mp.get(key)==1) {
//				
//				System.out.println(key+"-"+mp.get(key));
//				
//			}
//			
//		}
		
	
	public static void main(String[] args) {
		
		String str="SHubhamshubham";
		
		HashMap<Character, Integer>mp=new HashMap<>();
		
		for(int i=0; i<=str.length()-1; i++) {
			
			char S1 = str.charAt(i);
			
			if(mp.containsKey(S1)) {
				
				mp.put(S1, mp.get(S1)+1);
				
			}
			else {
				
				mp.put(S1, 1);
				
			}
			
			
		}
		
		Set<Character> allkeys = mp.keySet();
		
//		for(Character key:allkeys) {
//			
//			if(mp.get(key)>1) {
//				
//				System.out.println(key+"-"+mp.get(key));
//				
//			}
//			
//		}
		
		
		for(Character key:allkeys) {
			
			if(mp.get(key)==1) {
				
				System.out.println(key+"-"+mp.get(key));
				
			}
			
		}
		
	}
		
		
	
		
	
	
	
	
	
		  
		  
		
		  
		  
	
}
