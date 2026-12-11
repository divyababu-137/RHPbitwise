import java.util.*;
class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int q = sc.nextInt();
    int[][] arr = new int[q][3];
    for(int i=0;i<q;i++){
      arr[i][0]=sc.nextInt();
      arr[i][1]=sc.nextInt();
      arr[i][2]=sc.nextInt();
    }
    
    int[] dp = new int[n+2];
    
    Arrays.fill(dp,0);
    // Arrays.sort(arr,Comparator.comparingInt(row -> row[2]));
    Arrays.sort(arr, (a,b) -> {
    if(a[2] != b[2])
        return Integer.compare(a[2],b[2]);

    return Integer.compare(a[0],b[0]);
    });
    
    
	int currentL = arr[0][0];
	int currentR = arr[0][1];
	int currentX = arr[0][2];
	
	for(int i = 1; i < q; i++) {
	
	    int nextL = arr[i][0];
	    int nextR = arr[i][1];
	    int nextX = arr[i][2];
	
	    if(currentX == nextX && nextL <= currentR) {
	
	        currentR = Math.max(currentR, nextR);
	
	    }
	    else {
	
	        
	        dp[currentL]++;
	        dp[currentR + 1]--;
	
	        // Start a new range
	        currentL = nextL;
	        currentR = nextR;
	        currentX = nextX;
	    }
	}
	
	
	dp[currentL]++;
	dp[currentR + 1]--;
	int[] presum = new int[n+1];
	int sum = 0;

	for(int i = 1; i <= n; i++) {
	
	    sum += dp[i];
	
	    presum[i] = sum;
	
	    System.out.print(presum[i] + " ");
	}
		  
    
    
  }
}