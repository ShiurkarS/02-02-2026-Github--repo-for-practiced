package Logical_Proggram;

public class Reverse_Each_Word_In_Statement {
//	public static void main(String[] args) {
		
//		String S1="My name is shubham";
//		  String[] ar = S1.split(" ");
//		  
//		  for(int i=0; i<=S1.length()-1; i++) {
//			  
//			  
//			  String org = ar[i];
//			  
//			  String rev1="";
//			  
//			  for(int j=org.length()-1; j>=0; j-- ) {
//				  
//				  rev1=rev1+org.charAt(j);
//				  
//				  
//			  }
//			  
//			  System.out.println(rev1);
//			  
//			  
//		  }
		  
		


	
public static void main(String[] args) {
	
	String str="my name is shubham";
	String[] ar = str.split(" ");
	
	for(int i=0; i<=str.length()-1; i++) {
		
		String org = ar[i];
		
		String rev1="";
		
		
		for(int j=org.length()-1; j>=0; j--) {
			
			rev1=rev1+org.charAt(j);
			
			
		}
		
		System.out.println(rev1);
		
		
	}
}
		
			
	}

		
		
		
		
		
		
		
		
		
		
		
		
		
		
	


