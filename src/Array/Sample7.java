package Array;

import java.util.Arrays;

public class Sample7 {
	
	public static void main(String[] args) {
		
		String Ar[]= {"Zebra","Anurag","Shubham","Rakesh","prasheel"};
		
		System.out.println(Ar.length);
		System.out.println(Ar[1]);
		
		Arrays.sort(Ar);
		
		System.out.println("===========================================");
		
		for(int i=0; i<=4; i++) {
			
			System.out.println(Ar[i]);
			
		}
		
		System.out.println("===========================================");
		
		for(int i=4; i>=0; i--) {
			
			System.out.println(Ar[i]);
			
		}
	}

}
