public class EvenOdd {
  public static void main(String[] args) {
    int num = 100 ;
    for(int i=1; i<=num; i++){
      if(i%2==0){
        System.out.println("Even: "+ i);
      }else if(i%3==0){
        System.out.println("odd: "+ i);
      }
    }
  }
}
