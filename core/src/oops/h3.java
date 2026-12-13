package oops;

import java.util.function.Predicate;

public class h3 {

	public static void main(String[] args) {
		
		Predicate<Integer>pred=(t)->{return t>5&&t<10;};
		
		System.out.println(pred.test(6));

	}

}
