package multithreding;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class f3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Runnable run=()->{
			
			System.out.println("some task");
	};
	Runnable run1=()->{
		
		System.out.println("wish happy birthday");
};

ScheduledExecutorService  ex=Executors.newSingleThreadScheduledExecutor();

      ex.schedule(run1, 5, TimeUnit.SECONDS);
      ex.schedule(run, 6, TimeUnit.SECONDS);
      
      
      ex.shutdown();


}
}
