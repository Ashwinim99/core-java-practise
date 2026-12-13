package streamapi;

import java.util.List;
import java.util.ArrayList;

public class s1 {

	public static void main(String[] args) {
		
    List<Integer>list =new ArrayList<Integer>();
    list.add(20);
    list.add(34);
    list.add(798);
    list.add(56);
    
    list.stream()
    .forEach((t)->{System.out.println(t*2);});
	}

}
