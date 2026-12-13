package exceptionhandling;

public class Trywithresource {

	public static void main(String[] args) {
	try(Test test= new Test()){
		System.out.println("******");
	}
catch(Exception ex)
{
	ex.printStackTrace();
}
	System.out.println("^^^^^");
	}

}
class Test implements AutoCloseable{
	public void close()throws Exception {
		System.out.println("shut the resource");
	}
}