package streamapi;

public class cons2 {

	public static void main(String[] args) {
		consumer<Integer> con=(t)->{System.out.println(t);};
        con.accept(40*6); 
	
	}


	}


interface consumer1<T>{
	void accept(T t);
}