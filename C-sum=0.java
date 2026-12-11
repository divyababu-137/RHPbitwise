import java.util.*;
public class Main{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[][] arr = new int[n][2];
		long lt=0;
		long rt=0;
		for(int i=0;i<n;i++){
			arr[i][0]=sc.nextInt();
			arr[i][1]=sc.nextInt();
			lt+=arr[i][0];
			rt+=arr[i][1];
		}
		if(lt>0 || rt<0){
			System.out.println("No");
	      	return;
	    }
	    else{
	    	System.out.println("Yes");
	      	for(int i=0;i<n;i++){
	      		long val=arr[i][0];
	      		long toadd = Math.min((long)(arr[i][1]-arr[i][0]),-lt);
	      		val+=toadd;
	      		lt+=toadd;
	            System.out.print(val+" ");
	        }
	        System.out.println();
	        
	    }
      
    
    
    
    
  }
  
}