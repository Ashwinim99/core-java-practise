package streamapi;

public class seven {

	public static void main(String[] args) {
		Predicate<Integer>pred=(t)->{return  t%2==0;};
		System.out.println(pred.Test(24));

	}

}
interface Predicate<T>{
	boolean  Test(T t);
}
