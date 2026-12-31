package streamapi;

public class two {

	public static void main(String[] args) {
		I_call w=(i)->{System.out.println(i);};
           w.add(20*2);
		
}

}
interface I_call{
void add(int i);

}