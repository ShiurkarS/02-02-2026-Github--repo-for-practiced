package Logical_Proggram;

import java.util.LinkedHashSet;

import javax.smartcardio.ATR;

public class remove_duplicate_elements_from_arrays {
	
	public static void main(String[] args) {
		
	
//		int ar[]= {11,12,12,12,13,14,15,15,16,17,17};
//		
//		LinkedHashSet<Integer>lhs=new LinkedHashSet<>();
//		
//		for(int num:ar) {
//			
//			lhs.add(num);
//			
//			
//		}
//		
//		System.out.println(lhs);
		
		
		
		
		int ar[]= {11,12,13,13,14};
		
	
		LinkedHashSet<Integer>lhs=new LinkedHashSet<>();
		
		for(int i=0; i<=ar.length-1; i++) {
			
			lhs.add(ar[i]);
			
		}
			
		System.out.println(lhs);
		
	}

}
