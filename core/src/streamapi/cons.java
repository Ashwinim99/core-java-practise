package streamapi;

public class cons {

	public static void main(String[] args) {
		
		consumer<String> con=(t)->{System.out.println(t.length());};
         con.accept("pune"); 
	
	}
}
interface consumer<T>
{
	void accept(T t);
}



