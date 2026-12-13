package core;

public class One {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		I_calculate<String,String> i=new Demo();
		System.out.println(i.calc("ashu","nandu"));
	}

}
interface I_calculate<T,R>{
	public R calc(T t1,T t2);
}
class Demo implements I_calculate<String,String>{
	public String calc(String s,String S1) {
		return s+S1;
	}
}