package streamapi;
import java.util.Optional;

import java.util.List;

public class h5 {

	public static void main(String[] args) {
		
		Optional<Integer>ops=List.of(11,13,12,16,18,21)
				.stream()
				.min((i,j)->{return Integer.compare(i, j);});
		
		System.out.println(ops.get());
	}

}
