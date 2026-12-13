package setinterface;
public class six {

	public static void main(String[] args) {
		
		I_gen<String,Integer>jung=(i,a)->{
			System.out.println(i.length()+a);};
		jung.display("ashwini", 10);
		
		I_gen<String,String>g=(i,a)->{
			System.out.println(i.length()+a.length());};
		g.display("ashwini", "ashu");
	}

}
interface I_gen<T,A>{
	void display(T i,A a);
}