package Access_Specifiers;

 class defaultSample1 {

	int num1;
	
	defaultSample1(){
		
		num1=5;
		
	}
	
	void Squareofno() {
		
		System.out.println(num1*num1);
	}
	
	public static void main(String[] args) {
		
		defaultSample1 XX=new defaultSample1();
		XX.Squareofno();
		System.out.println(XX.num1);
	}

}
