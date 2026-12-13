package multithreding;

public class f10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("demo");
		employee sr=new employee();
		
		Thread t1=new Thread(()->{
			
			sr.reader();
		});
Thread t2=new Thread(()->{
	      try {
	    	  Thread.sleep(2000);
	      }
	      catch(InterruptedException e){
	    	  e.printStackTrace();
	    	  
	    	  
	      }
			sr.writer();
			
		});
            t1.start();
            t2.start();
}
}
class employee{
	 volatile boolean flage=true;
	
	  public void reader() {
		while(flage) {
			
		}
		System.out.println("reader stopeed");
	}
	public void writer() {
		
		flage=false;
	}
}

