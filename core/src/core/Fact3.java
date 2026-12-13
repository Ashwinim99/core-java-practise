package core;

public class Fact3 {

	public static void main(String[] args) {
		int num=8;
		int i=1;
		int fact=1;
		
		while(i<=num) {
			fact=fact*=i;
			i++;
		}
		System.out.println(fact);
		

	}

}
