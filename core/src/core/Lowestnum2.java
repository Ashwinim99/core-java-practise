package core;

public class Lowestnum2 {

	public static void main(String[] args) {
		int arr[]= {23,567,980,789};
		int num=2147483647;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<num) {
				num=arr[i];
			}
		}
		System.out.println(num);
		
		
		

		}

}
