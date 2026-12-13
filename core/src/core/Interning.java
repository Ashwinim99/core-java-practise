package core;

public class Interning {

	public static void main(String[] args) {
		String s3=("xyz");
		String s4=("xyz");
		String s1=new String("xyz");
		String s2=new String("xyz");
		
//		String s3=("xyz");
		System.out.println(s1==s2.intern());
		

	}

}
