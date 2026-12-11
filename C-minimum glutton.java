import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    long x = sc.nextLong();
    long y = sc.nextLong();
    long[] swarr = new long[n];
    long[] saarr = new long[n];
    for(int i=0;i<n;i++){
      swarr[i] = sc.nextInt();
    }
    for(int i=0;i<n;i++){
      saarr[i] = sc.nextInt();
    }
    int swcount = 0;
    int numsw =0;
    Arrays.sort(swarr);
    Arrays.sort(saarr);
    for(int i=n-1;i>=0;i--){
       if(swcount<=x){
         swcount=swcount+swarr[i];
         numsw++;
       }
       else{
         break;
       }
    }
    int sacount =0;
    int numsa =0;
    for(int i=n-1;i>=0;i--){
       if(sacount<=y){
         sacount=sacount+saarr[i];
         numsa++;
       }
       else{
         break;
       }
    }
    int min =0;
    min = Math.min(numsw,numsa);
    System.out.println(min);
   
  }
}