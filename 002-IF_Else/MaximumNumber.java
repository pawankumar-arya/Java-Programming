// package 002-IF_Else;

public class MaximumNumber {
  public static void main(String[] args) {
    int a = 10, b = 20;
    if(a > b) {
      System.out.println(a + " is the maximum number");
    } else if(b > a) {
      System.out.println(b + " is the maximum number");
    } else {
      System.out.println("Both numbers are equal");
    }
  }
}
