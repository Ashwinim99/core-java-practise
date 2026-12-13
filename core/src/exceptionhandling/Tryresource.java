package exceptionhandling;

public class Tryresource {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try(Abcd ab=new Abcd();)
{
	System.out.println("******");
}
catch(Exception ex)
{
	
}
System.out.println("^^^^^^^");
	}

}
class Abcd implements AutoCloseable
{
	public void close()throws Exception{
		System.out.println("shut out the resource of...");
	}
}

