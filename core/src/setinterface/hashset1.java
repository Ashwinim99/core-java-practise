package setinterface;
import java.util.HashSet;
public class hashset1 {

	public static void main(String[] args) {
		HashSet<Integer> arr=new HashSet<Integer>();
		
		arr.add(10);
		arr.add(20);
		arr.add(30);
		arr.add(40);
		arr.add(20);
		arr.add(40);
		
		
		System.out.println(arr.size());
        System.out.println(arr);
        System.out.println(arr.contains(20));
        System.out.println(arr);
        System.out.println(arr.remove(3));
        System.out.println(arr.removeAll(arr));
        System.out.println(arr);
        System.out.println(arr.isEmpty());
        
        
		
	}

}
