package core;

public class Primerange3 {

	public static void main(String[] args) {
		
		int sum=0;
		int counter=0;
		
		for(int i=1;i<50;i++) {
			if(i==1) {
				continue;
			}
			boolean flage=false;
			for(int j=2;i<j;j++) {
				if(i%j==0) {
					flage=true;
					break;
					
					
					
				}
			}
			if(flage==false) {
				System.out.println("prime:"+i);
				sum=sum+i;
				counter++;
			}
		}
		System.out.println(sum);
		System.out.println(counter);

	}
	}

