import java.util.Scanner ;
public class Fibonacci{
  public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    System.out.print("input: ");
    int n=sc.nextInt();
    int firstTerm = 0 ;
    int secondTerm = 1 ;
    for(int i=1; i<=n; i++){
      int LastTerm = firstTerm + secondTerm ;
      if(i==n){
        System.out.println(LastTerm);
      }
      firstTerm = secondTerm ;
      secondTerm = LastTerm ;
    }
  }
}