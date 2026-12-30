package oops;

import java.util.function.Predicate;

public class h5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Predicate<Integer>pred=(t)->{return t>100;};
		Predicate<Integer>pred2=pred.and((t)->{return t>1000;});
		System.out.println(pred2.test(1980));
		}
	}


