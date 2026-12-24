// package 002-IF_Else;
public class YoungOfThree {
  public static void main(String[] args) {
    int a = 10, b = 20, c = 30;
    if(a<b && a<c){
      System.out.println("a is the youngest");
    }else if(b<a && b<c){
      System.out.println("b is the youngest");
    }else{
      System.out.println("c is the youngest");
    }
  }
}
