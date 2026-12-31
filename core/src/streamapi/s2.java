package streamapi;

import java.util.ArrayList;
import java.util.List;

public class s2 {

	public static void main(String[] args) {
		 List<Integer>list =new ArrayList<Integer>();
		    list.add(23);
		    list.add(34);
		    list.add(798);
		    list.add(56);
		    
		    list.stream()
		    .filter((i)->{return i%2==0;})
		    .forEach((t)->{System.out.println(t);});
			}
}