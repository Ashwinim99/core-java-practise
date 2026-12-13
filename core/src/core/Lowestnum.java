package core;

public class Lowestnum {

	public static void main(String[] args) {
		int arr[]= {452,25,789,1256};
		int num=2147483647;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<num) {
				num=arr[i];
			}
		}
			System.out.println(num);
			
		}

		}


