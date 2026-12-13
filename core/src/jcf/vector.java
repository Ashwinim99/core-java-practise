package jcf;

import java.util.Vector;

public class vector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Vector<String>v=new Vector<String>();
       v.add("ashu");
       v.add("nANDU");
       v.add("shradha");
       
       System.out.println(v);
       System.out.println(v.size());
       System.out.println(v.get(2));
       System.out.println(v.getLast());
       System.out.println(v.getFirst());
       v.add(1, "Sushy");
       System.out.println(v);
       v.set(3, "sujal");
       System.out.println(v);
       System.out.println(v.contains("ashu"));
	}

}
