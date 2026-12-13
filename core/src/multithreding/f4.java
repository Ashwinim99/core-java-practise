package multithreding;

import java.util.concurrent.Callable;

public class f4 {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		
		
//		Callable<String> c=()->{return "hello";};
//		System.out.println(c.call());
//		
//		Runnable run=()->{System.out.println("hello");};
//		run.run();
		
		Callable<Integer>c=()->{return 100;};
		System.out.println(c.call());
		
		Runnable run=()->{System.out.println(10+10);};
		run.run();
		
	}

}
