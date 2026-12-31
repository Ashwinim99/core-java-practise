package streamapi;

public class four {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	

		I_junglebook <String>jung=(i,j,k)->{
			System.out.println(i.toUpperCase()+":"+j.toUpperCase()+":"+k.toUpperCase());};
		jung.display("abc", "pqr","ijkl");
		
		I_junglebook <Integer>jung1=(i,j,k)->{
			System.out.println(i+j+k);};
        jung1.display(10, 40,70);
        
	}

}
interface I_junglebook<T>{
	void display(T i,T j ,T k);
}

