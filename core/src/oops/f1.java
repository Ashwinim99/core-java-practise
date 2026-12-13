package oops;

public class f1 {

	public static void main(String[] args) {
		
        I_gen<Integer,Integer,Integer>  gen=(t,a)->{
        	return t+a;
        };
        System.out.println(gen.add(100, 10));
		
	}

}
interface I_gen <T,A,R>{
 R add ( T t1,A a1);
}
