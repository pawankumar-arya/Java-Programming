public class sumOfDigit {
  public static void main(String[] args) {
    int num = 123456789 ;
    int sum = 0 ;
    for(int i = num; i>0 ; i/=10){
      int digit = i%10 ;
      sum += digit ;
    }
    System.out.println(sum);
  } 
}
