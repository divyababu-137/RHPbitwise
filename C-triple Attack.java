import java.util.*;
class Main{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();
		}
		long t=0;
		for(int i=0;i<n;i++){
			long h=arr[i];
			if(h>=5){
			  t+=3*(h/5);
			  h=h%5;
			}
			while(h>0){
				t++;
			if(t%3!=0){
				h=h-1;
				
			}
			else{
				h=h-3;
			}
			
			}
		}
		System.out.println(t);
	}
}