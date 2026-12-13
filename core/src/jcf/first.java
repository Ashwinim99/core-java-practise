package jcf;

import java.util.LinkedList;

public class first {

	public static void main(String[] args) {

    LinkedList<Integer>list=new LinkedList<Integer>();
    
    list.add(10);
    list.add(20);
    list.add(30);
    
    System.out.println(list);
    System.out.println(list.size());
    System.out.println(list.get(2));
    System.out.println(list.getFirst());
    System.out.println(list.getLast());
    list.add(0, 90);
    System.out.println(list);
    list.set(1, 78);
    System.out.println(list);
    System.out.println(list.contains(90));
    System.out.println(list.isEmpty());
	}

}
