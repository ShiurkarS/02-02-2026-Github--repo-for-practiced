package Access_Specifiers;

public class Protected_Sample1 {
	
	protected int  num2;
	
	 protected Protected_Sample1(){
		
		 num2=300;
		
	}
	
	protected void Squareofno() {
		
		System.out.println(num2*num2);
	}
	
	public static void main(String[] args) {
		
		Protected_Sample1 XX=new  Protected_Sample1();
		
		XX.Squareofno();
		System.out.println(XX.num2);
	}

}
