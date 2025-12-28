
package Logical_Proggram;

import java.util.LinkedHashSet;

public class xxxxxxxxxxxx {


	public static void main(String[] args) {
		
		String str="My name is shubham";
		String[] ar = str.split(" ");
		
		for(int i=0; i<=str.length()-1; i++) {
			
			String org = ar[i];
			
			 String  rev = revString(org);
			 System.out.println(rev+" ");
			 
			
			
		

		
		
		
		
	}


		

		}

	private static String revString(String org) {
		
		String S1="";
		
		for(int j=org.length()-1; j>=0; j--) {
			
			S1=S1+org.charAt(j);
			
			
		}
		
		return S1;
	}
	
}
	
	