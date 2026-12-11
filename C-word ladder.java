import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine();
    String t = sc.nextLine();
    char[] x = s.toCharArray();
    int count =0;
    for(int i=0;i<s.length();i++){
      if(s.charAt(i)==t.charAt(i)) continue;
      if(s.charAt(i) != t.charAt(i)){
        count++;
      }
    }
    System.out.println(count);
    for(int i=0;i<s.length();i++){
      if(x[i]>t.charAt(i)){
        x[i]=t.charAt(i);
        System.out.println(new String(x));
      }
    }
    for(int i=s.length()-1;i>=0;i--){
      if(x[i]!=t.charAt(i)){
        x[i]=t.charAt(i);
        System.out.println(new String(x));
      }
    }
    
  }
}