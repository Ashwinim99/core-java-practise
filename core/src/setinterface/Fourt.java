package setinterface;
import java.util.LinkedHashSet;

public class Fourt {

	public static void main(String[] args) {
	
		LinkedHashSet<Integer>set=new LinkedHashSet<>();
		set.add(10);
		set.add(20);
		set.add(30);
		set.add(10);
		set.add(40);
		
		
		System.out.println(set);
		System.out.println(set.size());
		System.out.println(set.contains(10));
		System.out.println(set.remove(10));
		System.out.println(set.isEmpty());
	}

}
