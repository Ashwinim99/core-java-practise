package core;

public class Fifth {

	public static void main(String[] args) {
	
		employee e1=new employee();
		employee e2=new employee() ;
		employee e3=new employee() ;
		
			
		e1.name="ashu";
		e2.name="nandu";
		e3.name="shradha";
		
		
		e1.company="cognizant";
		e2.company="google";
		e3.company="amazon";
		
		e1.salary1=89.900;
		e2.salary1=65.800;
		e3.salary1=789.900;
		
		
		System.out.println("name:"+e1.name); 
		System.out.println(employee.country);
//		System.out.println(e1.salary());
		System.out.println(e1.company);
		 System.out.println(e1.salary1);
		e1.work();
		
		System.out.println("name:"+e2.name); 
		System.out.println(employee.country);
//		System.out.println(e2.salary());
		System.out.println(e2.company);
		 System.out.println(e2.salary1);
		e2.work1();
		
		System.out.println("name:"+e3.name); 
		System.out.println(employee.country);
//		System.out.println(e3.salary());
		System.out.println(e3.company);
		 System.out.println(e3.salary1);
		e3.work2();
		


			
}
		
}
class employee{
	static String country="india";
    String name;
    String company;
    double salary1;
    
    	public void work () {
    	System.out.println("she is software devloper");
    	}
    	public void work1() {
    		System.out.println("she is software tester");
    	}
    	public void work2() {
    		System.out.println("she is HR");
    	}
//    	public double salary ()	{
//    		
//    	return 500000;	
//    	
//    	}
    	
    	
    	
} 


    	
    
    
    
	
	

