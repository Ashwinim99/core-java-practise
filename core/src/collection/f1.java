package collection;

import java.util.ArrayList;

public class f1 {

	public static void main(String[] args) {
		
		ArrayList<String> arr=new ArrayList<String>();
		arr.add("ashu");
		arr.add("nandu");
		arr.add("shradha");
		arr.add("shivani");
		arr.add("sushya");
		
		System.out.println(arr);
		System.out.println(arr.size());
		System.out.println(arr.get(3));
		System.out.println(arr.getFirst());
        System.out.println(arr.getLast());
        
        arr.add(4,"sujal");
        System.out.println(arr);
        arr.set(1, "mahi");
        System.out.println(arr);
        System.out.println(arr.contains("ashu"));
        System.out.println(arr.contains("sushya"));
        System.out.println(arr.containsAll(arr));
        System.out.println(arr.isEmpty());
     
	}
	

}



