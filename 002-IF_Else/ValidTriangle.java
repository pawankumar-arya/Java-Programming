// package 002-IF_Else;
public class ValidTriangle {
  public static void main(String[] args) {
    int a = 3, b = 4, c = 5;
    if(a+b>c && a+c>b && b+c>a){
      System.out.println("Valid triangle");
    }else{
      System.out.println("Invalid triangle");
    }
  }
}
