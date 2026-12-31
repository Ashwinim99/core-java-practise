package streamapi;

public class funs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      function <String,Integer>fun=(s)->{return s.length();};
      
      System.out.println(fun.apply("ashwini mupade"));
	}

}
interface function<T ,R>{
	 R apply(T t);
}
