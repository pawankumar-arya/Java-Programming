import java.util.Scanner;
public class CountVowel{
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("enter sentence: ");
    String sentence=sc.nextLine();
    String lowerStr = sentence.toLowerCase();
    int count = 0;
    for(int i=0; i<lowerStr.length(); i++){
      char ch = lowerStr.charAt(i);
      if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
        count++ ;
      }
    }
    System.out.println(count);
  }
}