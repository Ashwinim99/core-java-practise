package streamapi;

import java.util.Optional;

public class h4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//runtime ex
//		Optional<String>ops=Optional.ofNullable(null);
//		
//		ops.orElseThrow();
	
		
		//custom ex
Optional<String>ops=Optional.ofNullable("ghnb nm");
   String s=ops.orElseThrow(()->{return new DemoException();});
   System.out.println(s);
   
   
		
	}

}
class DemoException extends RuntimeException{
	
}
