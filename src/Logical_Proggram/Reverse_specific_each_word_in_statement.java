package Logical_Proggram;

public class Reverse_specific_each_word_in_statement {
//      public static void main(String[] args) {
//    	  
//    	  String S1="My name is shubham";
//    	  String[] ar = S1.split(" ");
//    	  
//    	  for(int i=0; i<=S1.length()-1; i++) {
//    		  
//    		  String org = ar[i];
//    		  
//    		  if(i==1 | i==2) {
//    			  
//    			  
//    			 String rev1 = (String) revString(org);
//    			 System.out.println(rev1+" ");
//    			  
//    		  }
//    		  else {
//    			  
//    			  System.out.println(org+" ");
//    		  }
//    		  
//    	  }
//    	  
//    	  
//    	  
//    	  
//
//	}
//
//	public static String revString(String org) {
//	
//		String rev1="";
//		
//		for(int j=org.length()-1; j>=0; j--) {
//			
//			rev1=rev1+org.charAt(j);
//			
//			
//		}
//		return rev1;
//    	  
    	  
	
	
	
  public static void main(String[] args) {
	
	  String str="My name is shubham";
	  String[] ar = str.split(" ");
	  
	  for(int i=0; i<=str.length()-1; i++) {
		  
		  String org = ar[i];
		  
		  
		  if(i==0 | i==1 | i==2 |i==3) {
			  
			  String rev = revString(org);
			  System.out.println(rev+" ");
		  }
		  else {
			  
			  System.out.println(org+" ");
		  }
		  
	  }
}

private static String revString(String org) {
	
	String rev1=" ";
	
	for(int j=org.length()-1; j>=0; j--) {
		
		rev1=rev1+org.charAt(j);
		
		
	}
	return rev1;
}  
	
	
	
    	  
    	  
    	  
    	  
    	  
    	  
    	  
    	  
    	  
    	  
    	  
    	  
    	  
    	  
    	  
    	  
    	  
	
      
}
