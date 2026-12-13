package streamapi;

public class five {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		I_gen<String,Integer>jung=(i,a)->{
			System.out.println(i.length()+a);};
		jung.display("ashwini", 10);
	}

}
interface I_gen<T,A>{
	void display(T i,A a);
}