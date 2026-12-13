package oops;

import java.util.function.Predicate;

public class h4 {

	public static void main(String[] args) {
		Predicate<Character>pred=(t)->{return t=='a'||t=='e'||t=='i'||t=='o'||t=='u';};
	System.out.println(pred.test('a'));
	System.out.println(pred.test('s'));
	System.out.println(pred.test('h'));
	System.out.println(pred.test('w'));
	System.out.println(pred.test('i'));
	System.out.println(pred.test('n'));
	System.out.println(pred.test('i'));
	
		}

}
