import java.util.Scanner ;
public class Factorial {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("input");
    int n=sc.nextInt();
    int count = 1 ;
    for(int i=1; i<=n; i++){
      count*=i ;
      if(i==n){
        System.out.println("factorial of "+n+" is: "+count);
      }
    }
  }
}
