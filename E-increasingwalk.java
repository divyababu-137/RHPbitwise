import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t= sc.nextInt();
    while(t-- >0){
      int n = sc.nextInt();
      int m = sc.nextInt();
      int[][] arr = new int[m][3];
      for(int i=0;i<m;i++){
        arr[i][0]=sc.nextInt();
        arr[i][1]=sc.nextInt();
        arr[i][2]=sc.nextInt();
      }
      Arrays.sort(arr,Comparator.comparingInt(row -> row[2]));
      long[] dp = new long[n+1];
      long[] npu = new long[m];
      long[] npv = new long[m];
      long ans = 0;
      for(int st=0,end=0;end<m;){
        while(end<m && arr[st][2]==arr[end][2]){
          end++;
        }
        for(int i=st;i<end;i++){
          int u = arr[i][0];
          int v = arr[i][1];
          npu[i]=dp[v]+arr[i][2];
          npv[i]=dp[u]+arr[i][2];
          ans = Math.max(ans,Math.max(npu[i],npv[i]));
        }
        for(int i =st;i<end;i++){
          int u = arr[i][0];
          int v = arr[i][1];
          dp[u]=Math.max(dp[u],npu[i]);
          dp[v]=Math.max(dp[v],npv[i]);
        }
        st=end;
      }
      System.out.println(ans);
    }
  }
}
