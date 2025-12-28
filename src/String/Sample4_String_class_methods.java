package String;

public class Sample4_String_class_methods {
	
	public static void main(String[] args) {
		
		String S1="Shubham";
		String S2="ABCD";
		String S3="abcd";
		String S4="my name is abcd";
		String S5="";
		String S6="abcaba";
		
		
	
		System.out.println(S1.isBlank());
		System.out.println(S1.isEmpty());
		System.out.println(S1.length());
		System.out.println(S1.indexOf('b'));
		System.out.println(S1.charAt(5));
		
		System.out.println("================");
		
		System.out.println(S2.equals(S3));
		System.out.println(S2.equalsIgnoreCase(S3));
		System.out.println(S2.toLowerCase());
		System.out.println(S3.toUpperCase());
		System.out.println(S1.length());
		
		System.out.println("==========================");
		
		System.out.println(S4.startsWith("my"));
		System.out.println(S4.endsWith("abcd"));
		System.out.println(S5.isBlank());
		System.out.println(S4.contains("is"));
		
	
		
		 
			
		}
	}


