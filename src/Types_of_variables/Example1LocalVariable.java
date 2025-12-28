package Types_of_variables;
public class Example1LocalVariable{
	
	int noA=12;
	
	public void Add() {
		
		int noB=13;
	    System.out.println(noA);
		System.out.println(noB);
	}
	
	public void Sub() {
		int noC=14;
		
		System.out.println(noA);
		System.out.println(noC);
	}
	
	public static void main(String[] args) {
		
		Example1LocalVariable xx=new Example1LocalVariable();
		xx.Add();
		xx.Sub();
	}
}