package streamapi;

public class one {

	public static void main(String[] args) {
		
		
		I_walk w=(int i,int j)->{System.out.println(i+j);};

		//		I_walk w=(i,j)->{System.out.println(i+j);};
		
		w.run(20, 60);
		
		
		

		
	}

}
interface I_walk{
void run(int i,int j);

}
