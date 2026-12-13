package oops;

public class f2 {

	public static void main(String[] args) {
		I_rim<Integer,Integer> ir=(i1,i2)->{return i1+i2;};
		System.out.println(ir.add(80, 67));
	}

}
interface I_rim<T,R>{
	R add(int t1 , int t2);
}
