// package 002-IF_Else;

public class CheckTriangle {
  public static void main(String[]args){
    int a=3,b=4,c=5;
    if(a==b && b==c){
      System.out.println("Equilateral triangle");
    }else if(a==b || b==c || a==c){
      System.out.println("Isosceles triangle");
    }else{
      System.out.println("Scalene triangle");
    }
  }
}
