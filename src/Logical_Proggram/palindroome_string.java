package Logical_Proggram;

import org.checkerframework.checker.units.qual.Length;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class palindroome_string {

public static void main(String[] args) {
	
//	String org="madam";
//	String dup="";
//	
//	
//	for(int i=org.length()-1; i>=0; i--) {
//		
//		dup=dup+org.charAt(i);
//	
//		
//	}
//	
//	System.out.println(dup);
//	
//	
//	if(org.equals(dup)) {
//		
//		System.out.println("Given string is palindrom string");
//		
//	}
//	else {
//		
//		System.out.println("Given string is not palindrom string");
//	}
	
	
	
     String str="MADAM";
     
    String dup="";
    
    for(int i=str.length()-1; i>=0; i--) {
    	
    
    	dup=dup+str.charAt(i);
    	
    	
    	
    }
    System.out.println(dup);
    
    if(dup.equals(str)) {
    	
    	System.out.println("Given no is palindrom no");
    	
    }
    else {
    	
    	System.out.println("Given no is not palindrom no");
    }
    
    
    	
	
	
   
    
    
	
	
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	





   
}
}
