public class PrimeCheck {
  public static void main(String[] args) {
    int n = 29;
    boolean primecheck = true ;
    if(n<=1){
      primecheck = false ;
    }else{
      for(int i=2; i<n; i++){
        if(n%i==0){
          primecheck = false ;
          break;
        }
      }
    }
    if(primecheck){
      System.out.println(n + " is a prime number");
    }else{
      System.out.println(n + " is not prime number");
    }
  }  
}
