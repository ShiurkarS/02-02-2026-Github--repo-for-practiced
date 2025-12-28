package Array;

import java.util.Arrays;

public class Sample5 {
	
	public static void main(String[] args) {
		
		String Ar[]=new String[5];
		
		Ar[0]="Shubham";
		Ar[1]="Omkar";
		Ar[2]="Anurag";
		Ar[3]="Prasheel";
		Ar[4]="rakesh";
		
		System.out.println(Ar.length);
		System.out.println(Ar[2]);
		
		
		System.out.println("===============================================");
		
		Arrays.sort(Ar);
		
		System.out.println("===============================================");
		
		for(int i=0; i<=3; i++) {
			
			System.out.println(Ar[i]);
			
		}
		
		System.out.println("================================================");
		
		
		for(int i=3; i>=0; i--) {
			
			System.out.println(Ar[i]);
			
		}
	}

}
