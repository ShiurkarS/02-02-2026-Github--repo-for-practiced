package Logical_Proggram;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

public class Remove_duplicate_char_from_string {
private static final String S22 = null;
private static final String SRR = null;

public static void main(String[] args) {
	
//            String str="abcdefgabc";
//            
//            LinkedHashSet<Character>lhs=new LinkedHashSet<>();
//            
//            for(int i=0; i<=str.length()-1; i++) {
//            	
//            	lhs.add(str.charAt(i));
//            	
//            	
//            }
//            String strr="";
//            
//            for(Character S222:lhs) {
//            	
//            	strr=strr+S222;
//            	
//            	
//            }
//            System.out.println(strr);
	
	

       String str="shubham123shubham123";
       
      LinkedHashSet<Character>lhs=new LinkedHashSet<>();
      
      for(int i=0; i<=str.length()-1; i++) {
    	  
    	  char S1 = str.charAt(i);
    	  
    	  lhs.add(S1);
    	  
    	  
    	  
      }
      
      String strr="";
      
      for(Character S22:lhs) {
    	  
    	  strr=strr+S22;
    	  
    	  
      }

      System.out.println(strr);

}
}
	
