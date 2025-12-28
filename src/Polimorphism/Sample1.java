package Polimorphism;

public class Sample1 {
	
	//Same method name with different parameter is called as method overloading
	
	public void M1(int A, int B) {
		
		System.out.println(A+B);
		
	}
	public void M1(int A ,int B,int C) {
		
		System.out.println(A+B+C);
		
	}
	public void M1(String name) {
		
		System.out.println(name);
		
	}

}
