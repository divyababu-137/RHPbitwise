import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n+1];
    for(int i=1;i<n+1;i++){
      arr[i]=sc.nextInt();
    }
    int[] lt = new int[n+1];
    int[] rt = new int[n+1];
    Arrays.fill(lt,Integer.MAX_VALUE);
    Arrays.fill(rt,Integer.MAX_VALUE);
    
    for(int start=1,end=1;end<=n;){
      //int start = 1;
      //int end = 1;
      while(end<=n && arr[start]==arr[end]){
        end++;
      }
      if(end<=n){
      	for(int i=start; i<end;i++){
      		lt[i]=end-i;
      	}}	
      		start = end;
    
    }
    for(int start=n, end=n; end>0; ){
    	while(end>0 && arr[start] == arr[end]){
    		end--;
    	}
    	if(end>=1){
    	 for(int i=start; i>end;i--){
        rt[i]=i-end;
        // start++;
      }
      }
      start=end;
    }
    for(int i=1;i<=n;i++){
    	System.out.print(Math.min(lt[i], rt[i]) + " ");
    }
    // for(int j=n;j>=1;j--){
      // int start = n;
      // int end = n;
      // if(arr[start]==arr[end]){
        // end--;
      // }
      // else{
        // rt[j]=end-start;
        // start--;
      // }
    
    // int min=Integer.MAX_VALUE;
    // for(int i=0;i<n;i++){
    	// min = Math.min(min,Math.min(lt[i],rt[i]));
    // }
    // System.out.println(min);
    
  }
}