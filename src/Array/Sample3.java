package Array;

public class Sample3 {
	public static void main(String[] args) {
		
		char Ar[]=new char [5];
		
		Ar[0]='A';
		Ar[1]='B';
		Ar[2]='C';
		Ar[3]='D';
		Ar[4]='E';
		
		System.out.println(Ar.length);
		System.out.println(Ar[3]);
		
		System.out.println("=================================================");
		
		
		for(int i=0; i<=4; i++) {
			
			System.out.println(Ar[i]);
			
		}
		
		System.out.println("===============================================");
		
		for(int i=4; i>=0; i--) {
			
			System.out.println(Ar[i]);
			
		}
		
	}

}
