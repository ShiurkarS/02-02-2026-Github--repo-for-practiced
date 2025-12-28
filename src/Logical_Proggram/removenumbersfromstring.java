package Logical_Proggram;

public class removenumbersfromstring {
	
	public static void main(String[] args) {
		
		
//		String num1="2Shubham@100";
//		String num2="";
//		
//		for(int i=0; i<=num1.length()-1; i++) {
//			
//			char S2 = num1.charAt(i);
//			
//			if(!Character.isDigit(S2)) {
//				
//				num2=num2+S2;
//				
//				
//			}
//			
//			
//		}
//		
//		System.out.println(num2);
		
		
		
		
		
	String Str="Shubham123";
	String S1="";
	
	for(int i=0; i<=Str.length()-1; i++) {
		
		char S11 = Str.charAt(i);
		
		
		if(!Character.isDigit(S11)) {
			
			S1=S1+S11;
			
			
		}
		
		
		
		
	}
	System.out.println(S1);
	
		
		
		
		
		
		
		
		

		
		
	}

}
