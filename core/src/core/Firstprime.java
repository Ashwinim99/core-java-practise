package core;

public class Firstprime {

	public static void main(String[] args) {
		int num =2;
		int sum=0;
		int counter=0;
		
		while(counter<50) {
			boolean flage=true;
			
			for(int i=2;i<num;i++) {
				if(num%i==0) {
					flage=false;
					break;
				}
			}
			if(flage) {
				System.out.println("prime:"+num);

				sum=sum+num;
				counter++;
			}
			num++;
		}
				System.out.println(sum);
				System.out.println(counter);
				
			}
		}
		
	


