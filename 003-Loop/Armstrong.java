public class Armstrong {
  public static void main(String[] args) {
    int num = 157;
    int sum = 0 ;
    for(int i = num; i > 0; i /= 10) {
      int digit = i % 10;
      sum += digit * digit * digit;
    }
    if(sum == num) {
      System.out.println(num + " is an Armstrong number.");
    } else {
      System.out.println(num + " is not an Armstrong number.");
    }
  }  
}
