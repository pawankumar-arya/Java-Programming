// package 002-IF_Else;

public class MultipleOf_5_7 {
  public static void main(String[] args) {
    int n = 35;
    if(n % 5 == 0 && n % 7 == 0) {
      System.out.println(n + " is a multiple of both 5 and 7");
    } else {
      System.out.println(n + " is not a multiple of both 5 and 7");
    }
  }
}
