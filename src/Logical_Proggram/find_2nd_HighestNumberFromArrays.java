//package Logical_Proggram;
//
//import java.util.ArrayList;
//import java.util.TreeSet;
//
//public class find_2nd_HighestNumberFromArrays {
//	
////	public static void main(String[] args) {
//		
////		int al[]= {10,11,12,13,14,14};
////		
////		TreeSet<Integer>tr=new TreeSet<>();
////		
////		for(int num:al) {
////			
////			
////			tr.add(num);
////			
////			
////		}
////		
////		System.out.println(tr.last());
////		System.out.println(tr.last()-1);
////		
////		ArrayList<Integer>al2=new ArrayList<>(tr);
////		
////		System.out.println(al2.get(al2.size()-2));
//		
//	
//
//	
	


package Logical_Proggram;

import java.util.ArrayList;
import java.util.TreeSet;

public class find_2nd_HighestNumberFromArrays{
	
//	public static void main(String[] args) {
//		
//		int ar[]= {12,14,13,11,10};
//		
//		
//		TreeSet<Integer>trr=new TreeSet<>();
//		
//		for(int S11:ar) {
//			
//			trr.add(S11);
//			
//		}
//		
//		System.out.println(trr.pollLast()-1);
//		
//		ArrayList<Integer>all=new ArrayList<>(trr);
//		
//		System.out.println(all.get(all.size()-2));
//	}
	
	
	
	
	
	public static void main(String[] args) {
		
		int ar[]= {10,11,14,13,15,15};
		
		TreeSet<Integer>tr=new TreeSet<>();
		
		for(int i=0; i<=ar.length-1; i++) {
			
//			int S1 = ar[i];
			
			for(int S11:ar) {
				
				tr.add(S11);
				
				
			}
			
			
			
			
		}
		
		System.out.println(tr.pollLast()-1);
		
		ArrayList<Integer>arr=new ArrayList<>(tr);
		
		System.out.println(arr.get(arr.size()-2));
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

                


