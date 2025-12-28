package Casting;

public class casting3 {
	
	public static void main(String[] args) {
		
		parent3 XX=new child3();
		XX.Phone();
	     
		
		child3 XXX=(child3)XX;
		XXX.Phone();
		XXX.car();
		
		
	
	}

}
