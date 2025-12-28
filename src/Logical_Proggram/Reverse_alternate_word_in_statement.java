package Logical_Proggram;

public class Reverse_alternate_word_in_statement {
//	public static void main(String[] args) {
		
//       String S1="My name is shubham";
//       String[] ar = S1.split(" ");
//       
//       for(int i=0; i<=S1.length()-1; i++) {
//    	   
//    	   String org = ar[i];
//    	   
//    	   if(i%2==0) {
//    		   
//    		   String rev1 = (String) revString(org);
//    		   
//    		   System.out.println(rev1 +" ");
//    		   
//    	   }
//    	   else {
//    		   
//    		   System.out.println(org +" ");
//    	   }
//    	   
//       }
//       
//		
//		
//	}
//
//	private static String revString(String org) {
//		
//		String rev="";
//		
//		for(int j=org.length()-1; j>=0; j-- ) {
//			
//			rev=rev+org.charAt(j);
//			
//			
//		}
//	
//		return rev;
	
	

	public static void main(String[] args) {
		
		String str="my name is shubham";
		String[] ar = str.split(" ");
		
		for(int i=0; i<=str.length()-1; i++) {
			
			String orgno = ar[i];
			
			if(i%2==0) {
				
				String rev = revString(orgno);
				System.out.println(rev+" ");
				
			}
			else {
				
				System.out.println(orgno+" ");
			}
			
		}
		
	}

private static String revString(String orgno) {
	
	String rev1="";
	
	for(int j=orgno.length()-1; j>=0; j--) {
		
		rev1=rev1+orgno.charAt(j);
		
	}
	return rev1;
}
		
		
		
}	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	

	
