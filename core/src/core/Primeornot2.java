package core;

public class Primeornot2 {

	public static void main(String[] args) {
		int num=13;
		boolean flage=false;
		
		for(int i=2;i<num;i++) {
			if(num%i==0) {
				flage=true;
				break;
				
			}
		}
		if(flage==false) {
			System.out.println("prime");
			
		}
		else {
			System.out.println("non prime");
		}
				
	}

}
