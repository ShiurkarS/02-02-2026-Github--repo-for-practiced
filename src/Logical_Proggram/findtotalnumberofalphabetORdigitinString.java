package Logical_Proggram;import org.apache.xmlbeans.impl.xb.xsdschema.WhiteSpaceDocument.WhiteSpace;

public class findtotalnumberofalphabetORdigitinString {
	


//	public static void main(String[] args) {
		
		
//		int countdigit=0;
//		int countspecialchar=0;
//		int countwhitespace=0;
//		int countletter=0;
//		
//		
//		String str="---sdfghj HI from 12345 ";
//		
//		
//		for(int i=0; i<=str.length()-1; i++) {
//			
//			char S2 = str.charAt(i);
//			
//			
//			if(Character.isDigit(S2)) {
//				
//				countdigit++;
//				
//				
//			}
//			else if(Character.isWhitespace(S2)) {
//				
//				countwhitespace++;
//				
//				
//			}
//			else if(Character.isLetter(S2)) {
//				
//				countletter++;
//				
//				
//			}
//			else {
//				
//				countspecialchar++;
//				
//			}
//			
//		}
//		
//		System.out.println("countdigit: "+countdigit);
//		System.out.println("countiswhitespace: "+countwhitespace);
//		System.out.println("count is letter: "+countletter);
//		System.out.println("count specialchar: "+countspecialchar);
		
		
		
	
	public static void main(String[] args) {
		
		
		int digcount=0;
		int whitecount=0;
		int specialcount=0;
		int lettercount=0;
		
		String str="SHUBHAM B 12345   234@ #   $  $SHIURKAR";
		
		
		for(int i=0; i<=str.length()-1; i++) {
			
			char S1 = str.charAt(i);
			
			if(Character.isDigit(S1)) {
				
				digcount++;
				
				
			}
			else if(Character.isLetter(S1)) {
				
				lettercount++;
				
				
			}
			else if(Character.isWhitespace(S1)) {
				
				whitecount++;
				
				
			}
			else {
				
				specialcount++;
				
				
			}
		}
		
		
		System.out.println("total no of : "+whitecount);
		System.out.println("total no of : "+digcount);
		System.out.println("total no of : "+lettercount);
		System.out.println("total no of : "+specialcount);
		
	}

		
		
	
	

}

		
	
	