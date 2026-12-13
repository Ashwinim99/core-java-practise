package streamapi;

public class supp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         supplier <String>sup=()->{return new String ("asbcd");};
         System.out.println(sup.get());
	}

}
interface supplier<T>
{
	T get();
	
}
