package Array;
public class Sample9{
	public static void main(String[] args) {
		
		int[][]Ar= {{11,12,13},{14,15,16},{17,18,19}};
		
		
		System.out.println(Ar.length);
		System.out.println(Ar[0][1]);
		
		System.out.println("=======================================");
		
		for(int i=0; i<=2; i++) {
			
			for(int j=0; j<=2; j++) {
				
				System.out.println(Ar[i][j]+" ");
				
			}
			
			System.out.println();
			
		}
		
		
		
	}
}