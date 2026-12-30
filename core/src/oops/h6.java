package oops;

import java.util.function.Predicate;

public class h6 {

	public static void main(String[] args) {
		Predicate<Integer>pred=(t)->{return t>100;};
		Predicate<Integer>pred2=pred.or((t)->{return t>1000;});
		System.out.println(pred2.test(198));
		}
	}
