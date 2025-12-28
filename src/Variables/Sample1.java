package Variables;

public class Sample1 extends Sample2{
	
	int A=13;
	
	public void M1() {
		
		int B=14;
		
		
		System.out.println(A);
		
		System.out.println(B);
		
	
	}
	
	
	public void M2() {
		
		int C=15;
		
		
		System.out.println(A);
		System.out.println(C);
		
	
        
	}
	
	public static void main(String[] args) {
		
		Sample1 XX=new Sample1();
		XX.M1();
		XX.M2();
	}

}
