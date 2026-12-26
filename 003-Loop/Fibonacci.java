import java.util.Scanner ;
public class Fibonacci {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int ft=0;
    int st=1;
    for(int i=1; i<=n; i++){
      int tt=ft+st;
      if(i==n){
        System.out.println(tt);
      }
      sc.close();
    }
  } 
}
