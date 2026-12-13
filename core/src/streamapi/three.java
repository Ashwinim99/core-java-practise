package streamapi;

public class three {

	public static void main(String[] args) {
		I_jungle <String>jung=(i,j)->{
			System.out.println(i.toUpperCase()+":"+j.toUpperCase());};
		jung.display("abc", "pqr");
		
		I_jungle <Integer>jung1=(i,j)->{
			System.out.println(i+j);};
        jung1.display(10, 40);
        
	}

}
interface I_jungle<T>{
	void display(T i,T j);
}

