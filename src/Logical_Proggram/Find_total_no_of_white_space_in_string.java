package Logical_Proggram;

public class Find_total_no_of_white_space_in_string {
	
//public static void main(String[] args) {
//	
//	String Str=" a b c d e ";
//	int count=0;
//	
//	for(int i=0; i<=Str.length()-1; i++) {
//		
//	char S22 = Str.charAt(i);
//	
//	if(S22==' ') {
//		
//		count++;
//		
//		
//	}
//	
//		
//	}
//	System.out.println("No of white space: "+count);
//	
//	
//	
//}
	
	
	public static void main(String[] args) {
		
		String str="S H U B H A M";
		int count=0;
		
		for(int i=1; i<=str.length()-1; i++) {
			
			char S1 = str.charAt(i);
			
			
			if(Character.isWhitespace(S1)) {
				
				
				
				count++;
				
	}
			
			
			
		}
		
		System.out.println(count);
	}
	
	
	
	
	
		
		
	
		
	
	}
		

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
			
		
		
		
		
		
		
	
	

