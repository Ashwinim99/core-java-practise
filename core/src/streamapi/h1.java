package streamapi;

import java.util.Optional;

public class h1 {

	
	static  int id=10;
	public static void main(String[] args) {
		
	Optional<Integer>ops=Optional.ofNullable(id);
	System.out.println(ops);
	
	
//isempty method
	
//		if(ops.isEmpty()) {
//			System.out.println("no value is present");
//			
//		}
//		else {
//			System.out.println(ops.get().toUpperCase());
//		}
	
	
	//ispresent method
//		if(ops.isPresent()) {
//			System.out.println(ops.get());
//			
//		}
//		else {
//			System.out.println("no such value presnt");
//		}
	
//	if(ops.isEmpty()) {
//		System.out.println("no value is present");
//	
//}
//else {
//	System.out.println(ops.get());
//}
	
	if(ops.isPresent()) {
		System.out.println(ops.get());
	
}
else {
	System.out.println("no value is present");
}
	}
}









// runnable is action 
// its support function interface 

//runnable r1=(system.out.println("default action");};
//r1.run;


//ispresentorelse:






 
