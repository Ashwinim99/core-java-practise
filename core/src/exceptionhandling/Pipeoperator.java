package exceptionhandling;

public class Pipeoperator {

	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			System.out.println(a/b);
			int []arr= {1,2,3,4};
			System.out.println(arr[5]);
		}
		catch(ArithmeticException | ArrayIndexOutOfBoundsException ex) {
			System.out.println("Exception occurred"); 
			
		}
	}

}
