package streamapi;

import java.util.Optional;

public class h2 {

	public static void main(String[] args) {
		
		Optional<String>ops=Optional.ofNullable("ashu");
	Optional<String>ops2=ops.or(()->{return Optional.of("nandu");});
		System.out.println(ops2);
		
		
		
	}
}